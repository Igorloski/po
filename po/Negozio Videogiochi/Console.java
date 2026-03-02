public class Console extends Prodotto {
    double prezzobase;
    String marca;
    String modello;
    int memoria;

    public Console(String codice, String titolo, double prezzo, int quantitaDisponibile,
                      String marca, String modello, int memoria ) {
            super(codice, titolo, prezzo, quantitaDisponibile);
              this.marca = marca;
              this.modello = modello;
              this.memoria = memoria;
    }
    @Override
    public void applicaSconto(double percentuale) {
        if (percentuale > 10){
            percentuale = 10;
        }
    }

    @Override
    public void mostraDettagli() {
        System.out.println("Codice: "+ codice + " ,Titolo: " + titolo + " ,Marca: " + marca);
        System.out.println("Modello: " + modello + " ,Memoria" + memoria + " ,Prezzo: " + prezzo + "$");
    }

    @Override
    public String toString(){
        String stringa = "[Console]" + marca + modello + " - " + memoria + "GB -$" + prezzo;
        return stringa; 
    }
    public double getPrezzobase() {
        return prezzobase;
    }public String getMarca() {
        return marca;
    }public String getModello() {
        return modello;
    }public int getMemoria() {
        return memoria;
    }
}
