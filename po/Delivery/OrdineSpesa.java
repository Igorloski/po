public class OrdineSpesa extends Ordine implements Tracciabile {

 private String nomeSupermarket;
 private int numeroBuste;
 private boolean richiedeTrasportoPesante;

public OrdineSpesa(String codiceOrdine, String indirizzoConsegna, int tempoPreparazioneMinuti , double importoTotale, 
                    String nomeSupermarket, int numeroBuste, boolean richiedeTrasportoPesante) {

                 super(codiceOrdine, indirizzoConsegna, tempoPreparazioneMinuti, importoTotale);

                 this.nomeSupermarket = nomeSupermarket;
                 this.numeroBuste = numeroBuste;
                 this.richiedeTrasportoPesante = richiedeTrasportoPesante;

                    }

  @Override
  public String getDettaglioOrdine() {
      return "Ordine Spesa da:" + this.nomeSupermarket + this.numeroBuste + "buste, Importo: $" + this.importoTotale +
      "indirizzo:" + this.indirizzoConsegna + "Codice:" + this.codiceOrdine;
   }

 @Override
    public double calcolaCostoConsegna(double distanzaKm) {
        double costoConsegna = 0.0;

        if (distanzaKm <= 3.0) {
            costoConsegna = 3.50;
        } else {
            double kmExtra = distanzaKm - 3.0;
            costoConsegna = 3.50 + (kmExtra * 0.60);
        }

        
        if (this.richiedeTrasportoPesante) {
            costoConsegna += 2.00; 
        }

        return costoConsegna; 
    }

    // --- IMPLEMENTAZIONE INTERFACCIA TRACCIABILE ---

    @Override
    public boolean corrispondeIndirizzo(String viaOQuartiere) {
        // La traccia chiede "case-insensitive" (ignora maiuscole/minuscole)
        // Quindi trasformiamo tutto in minuscolo prima di controllare.
        
        String indirizzoMinuscolo = this.indirizzoConsegna.toLowerCase();
        String ricercaMinuscola = viaOQuartiere.toLowerCase();
        
        // .contains() controlla se la parola è dentro la frase
        return indirizzoMinuscolo.contains(ricercaMinuscola);
    }

    @Override
    public boolean corrispondeStato(String statoDaCercare) {
        // ATTENZIONE! Per le stringhe NON USARE MAI "=="
        // Si usa .equals()
        return this.statoOrdine.equals(statoDaCercare);
    }
    // AGGIUNGI QUESTI METODI IN ORDINE SPESA
public String getNomeSupermarket() {
    return nomeSupermarket;
}

public int getNumeroBuste() {
    return numeroBuste;
}

public boolean isRichiedeTrasportoPesante() {
    return richiedeTrasportoPesante;
}

}







    

