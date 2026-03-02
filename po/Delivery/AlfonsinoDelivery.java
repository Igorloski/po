import java.io.*;
import java.util.ArrayList;

public class AlfonsinoDelivery {
    
    ArrayList<Ordine> listaOrdini;
    String cittaOperativa; 

    public AlfonsinoDelivery(String cittaOperativa){
         
        this.cittaOperativa = cittaOperativa;

        this.listaOrdini = new ArrayList<>();

    } 

  public void registraOrdine(Ordine ordine){

     this.listaOrdini.add(ordine);
     System.out.println("Ordine Aggiunto!!");

  }

  public Ordine cercaPerCodice(String codice) throws OrdineNonTrovatoException {

         for (Ordine o : this.listaOrdini){
                if (o.getcodiceOrdine().equals(codice)){
                    return o;
                }
         }       

     throw new OrdineNonTrovatoException("Ordine non trovato" + codice);
  }

  public ArrayList<Ordine> ricercaPerIndirizzo(String viaOQuartiere){

    ArrayList<Ordine> ordiniTrovati = new ArrayList<>();

    for (Ordine o : this.listaOrdini){
                if (o.getindirizzoConsegna().contains(viaOQuartiere)){
                    ordiniTrovati.add(o);
                }
  }
  return ordiniTrovati;
}

public ArrayList<Ordine> ricercaPerStato(String stato){

    ArrayList<Ordine> statotrovato = new ArrayList<>();

     for( Ordine o : this.listaOrdini){
        if (o.getStatoOrdine().equals(stato)){
            statotrovato.add(o);
        }
     }
  return statotrovato;
}

public void avviaConsegnaOrdine(String codice) throws OrdineNonTrovatoException, OrdineNonModificabileException {

    Ordine ordineDaLavorare = cercaPerCodice(codice);
    String statoAttuale = ordineDaLavorare.getStatoOrdine();

    if(statoAttuale.equals("CONSEGNATO")|| 
       statoAttuale.equals("ANNULLATO")) {
    
        throw new OrdineNonModificabileException("Impossibile modificare. Ordine: " + codice + " è " + statoAttuale);

    }
    ordineDaLavorare.avviaConsegna();

    System.out.println("Stato Aggiornato!!");

 
}
//Completa la consegna, calcola e stampa il costo di consegna.
//  Lancia eccezione se l'ordine non è in stato "IN_CONSEGNA"
public void completaConsegnaOrdine(String codice, double distanzaKm) throws OrdineNonTrovatoException, OrdineNonModificabileException{
    Ordine CompletaOrdine = cercaPerCodice(codice);
    String statoAttuale = CompletaOrdine.getStatoOrdine();
    double costo = CompletaOrdine.calcolaCostoConsegna(distanzaKm);

    if(!statoAttuale.equals("IN_CONSEGNA")) {
        throw new OrdineNonModificabileException("Impossibile modificare. Ordine: " + codice + " è " + statoAttuale);
}
 CompletaOrdine.completaConsegna();

 System.out.println("Ordine"+ codice + "consegnato");
 System.out.println("Costo di consegna:" + costo + "$");
 
}
//Annulla l'ordine. Lancia eccezione se l'ordine è già consegnato
public void annullaOrdine(String codice) throws OrdineNonTrovatoException, OrdineNonModificabileException {
    Ordine annulla = cercaPerCodice(codice);
    if( annulla.getStatoOrdine().equals("CONSEGNATO") ){
        throw new OrdineNonModificabileException("L'ordine" + codice + "e' stato consegnato");
    }
annulla.annullaOrdine();

}
public void stampaOrdini(){
  
    for( Ordine o : this.listaOrdini){
        String ordine = o.getDettaglioOrdine();

     System.out.println("Dettagli:" + ordine);

    }

}
// Calcola e restituisce la somma degli importi di tutti gli ordini cosegnati
 public double calcolaFatturatoTotale() {
   double Fatturato = 0; 

    for( Ordine o : this.listaOrdini){
      if( o.getStatoOrdine().equals("CONSEGNATO")){
          Fatturato += o.getimportoTotale();
      }
    }
    return Fatturato;
 }

public void salvaSuFile(String nomeFile) throws IOException {

    try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {

       for( Ordine o : this.listaOrdini){
          String riga = "";
          String base = o.getcodiceOrdine() + "|" + 
                        o.getindirizzoConsegna() + "|" + 
                        o.getimportoTotale() + "|" + 
                        o.getStatoOrdine() + "|" + 
                        o.gettempoPreparazioneMinuti();

        if (o instanceof OrdineCibo){
          OrdineCibo oc = (OrdineCibo) o; //Casting
          riga = "CIBO|" + base + "|" + oc.getNomeRistorante() + "|" + 
                oc.getNumeroPiatti() + "|" + oc.isRichiedePosateMonouso();
        } else if ( o instanceof OrdineSpesa){
            OrdineSpesa os = (OrdineSpesa) o; //Casting
            riga = "SPESA|" + base + "|" + os.getNomeSupermarket() + "|" + 
                   os.getNumeroBuste() + "|" + os.isRichiedeTrasportoPesante();
        } else if (o instanceof OrdineFarmacia){
            OrdineFarmacia of = (OrdineFarmacia) o; //Casting
            riga = "FARMACIA|" + base + "|" + of.getNomeFarmacia() + "|" + 
                   of.isRichiedeRicetta() + "|" + of.isUrgente();
        } 
        writer.println(riga);

       }
 
    }
}

    public void caricaDaFile(String nomeFile) throws IOException, FormatoFileException {

    // 1. Apro il file in lettura col try-with-resources
    try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
        String linea;
        
        // 2. Leggo finché ci sono righe
        while ((linea = br.readLine()) != null) {
            
            // 3. Spezzo la riga usando il separatore |
            String[] parti = linea.split("\\|");

           
            if (parti.length < 7) {
                throw new FormatoFileException("Riga malformata (dati insufficienti): " + linea);
            }

            try {
                // Estraggo i dati COMUNI 
                String tipo = parti[0];
                String codice = parti[1];
                String indirizzo = parti[2];
                double importo = Double.parseDouble(parti[3]);
                String stato = parti[4];
                int tempoPrep = Integer.parseInt(parti[5]);

                Ordine nuovoOrdine = null;

                // Estraggo i dati SPECIFICI in base al tipo
                if (tipo.equals("CIBO")) {
                    String rist = parti[6];
                    int piatti = Integer.parseInt(parti[7]);
                    boolean posate = Boolean.parseBoolean(parti[8]);
                
                    nuovoOrdine = new OrdineCibo(codice, indirizzo, tempoPrep, importo, rist, piatti, posate);

                } else if (tipo.equals("SPESA")) {
                    String market = parti[6];
                    int buste = Integer.parseInt(parti[7]);
                    boolean pesante = Boolean.parseBoolean(parti[8]);

                      nuovoOrdine = new OrdineSpesa(codice, indirizzo, tempoPrep, importo, market, buste, pesante);

                } else if (tipo.equals("FARMACIA")) {
                    String farm = parti[6];
                    boolean ricetta = Boolean.parseBoolean(parti[7]);
                    boolean urgente = Boolean.parseBoolean(parti[8]);

                     nuovoOrdine = new OrdineFarmacia(codice, indirizzo, tempoPrep, importo, farm, ricetta, urgente);
                } else {
                    throw new FormatoFileException("Tipo ordine sconosciuto: " + tipo);
                }

                // 6. IMPORTANTE: Ripristino lo stato e l'importo
                // Il costruttore di solito mette "IN_PREPARAZIONE" di default.
                // Noi dobbiamo forzare lo stato letto dal file.
                nuovoOrdine.setStatoOrdine(stato); 
                nuovoOrdine.setImportoTotale(importo);

            
                this.listaOrdini.add(nuovoOrdine);

            } catch (NumberFormatException e) {
                throw new FormatoFileException("Errore nel formato numerico della riga: " + linea);
            }
        }
    }
}


}










