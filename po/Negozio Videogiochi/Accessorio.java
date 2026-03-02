public class Accessorio extends Prodotto {
   double prezzobase;
   String tipo;
   String compabilita;
   boolean wireless;

    public Accessorio(String codice, String titolo, double prezzo, int quantitaDisponibile,
                      String tipo, String compabilita, boolean wireless ) {
            super(codice, titolo, prezzo, quantitaDisponibile);
              this.tipo = tipo;
              this.compabilita = compabilita;
              this.wireless = wireless;
    }
    @Override
    public void applicaSconto(double percentuale) {
        if (percentuale > 15 && wireless == true){
            percentuale = 15;
        } else {
            double sconto = (prezzo * percentuale)/ 100;
              prezzo -= sconto;
        }
    }

    @Override
    public void mostraDettagli() {
        System.out.println("Codice: "+ codice + " ,Tipo:"+ tipo + " ,Titolo: " + titolo + " ,Compatibilita: " + compabilita);
        System.out.println("e' wireles: " + wireless +" ,Prezzo: " + prezzo + "$");
    }

    @Override
    public String toString(){
        String stringa = "[Accessorio]" + tipo + " - " + titolo + " - $" + prezzo;
        return stringa; 
    }
    public double getPrezzobase() {
        return prezzobase;
    }public String getTipo() {
        return tipo;
    }public String getCompabilita() {
        return compabilita;
    }public boolean isWireless() {
        return wireless;
    }
    
}
