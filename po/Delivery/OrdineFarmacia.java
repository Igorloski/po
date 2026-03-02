public class OrdineFarmacia extends Ordine implements Tracciabile {

 private String nomeFarmacia;
 private boolean richiedeRicetta;
 private boolean urgente;

public OrdineFarmacia(String codiceOrdine, String indirizzoConsegna, int tempoPreparazioneMinuti , double importoTotale, 
                    String nomeFarmacia, boolean richiedeRicetta, boolean urgente) {

                 super(codiceOrdine, indirizzoConsegna, tempoPreparazioneMinuti, importoTotale);

                 this.nomeFarmacia = nomeFarmacia;
                 this.richiedeRicetta= richiedeRicetta;
                 this.urgente = urgente;

                    }

  @Override
  public String getDettaglioOrdine() {
      return "Ordine Farmacia da:" + this.nomeFarmacia + "Ricetta:" + this.richiedeRicetta +
      "Urgente:" + this.urgente + "Indirizzo:" + this.indirizzoConsegna + "Codice:" + this.codiceOrdine;
   }

 @Override
    public double calcolaCostoConsegna(double distanzaKm) {
        double costoConsegna = 0.0;

        if (distanzaKm <= 5.0) {
            costoConsegna = 4.00;
        } else {
            double kmExtra = distanzaKm - 5.0;
            costoConsegna = 4.00 + (kmExtra * 0.80);
        }

        
        if (this.urgente) {
            costoConsegna += 3.00; 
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
    
public String getNomeFarmacia() {
    return nomeFarmacia;
}

public boolean isRichiedeRicetta() {
    return richiedeRicetta;
}

public boolean isUrgente() {
    return urgente;
}
}







    

