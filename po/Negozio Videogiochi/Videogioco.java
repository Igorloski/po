public class Videogioco extends Prodotto {
    double prezzobase;
    String piattaforma;
    String genere;
    boolean usato;

    public Videogioco(String codice, String titolo, double prezzo, int quantitaDisponibile,
                      String piattaforma, String genere, boolean usato ) {
            super(codice, titolo, prezzo, quantitaDisponibile);
              this.piattaforma = piattaforma;
              this.genere = genere;
              this.usato = usato;
    }
    @Override
    public void applicaSconto(double percentuale) {
        if (usato = true){
            prezzo = (prezzo * 30)/100;
        } else {
            double sconto = (prezzo * percentuale)/ 100;
               prezzo -= sconto;
        }
    }

    @Override
    public void mostraDettagli() {
        System.out.println("Codice: "+ codice + " ,Titolo: " + titolo + " ,Piattaforma: " + piattaforma);
        System.out.println("Genere: " + genere + " ,Prezzo: " + prezzo + "$ ,Usato: " + usato);
    }
    
    @Override
    public String toString(){
        String stringa = "[VideoGioco]" + titolo + "-" + piattaforma + "-$" + prezzo;
        return stringa; 
    }
    public double getPrezzobase() {
        return prezzobase;
    }public String getPiattaforma() {
        return piattaforma;
    }public String getGenere() {
        return genere;
    }public boolean isUsato() {
        return usato;
    }
}
