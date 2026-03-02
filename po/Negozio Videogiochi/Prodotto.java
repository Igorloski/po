public abstract class Prodotto implements Vendibile,Scontabile {
   protected String codice;
    protected String titolo;
    protected double prezzo;
    protected int quantitaDisponibile;

    public Prodotto(String codice, String titolo, double prezzo, int quantitaDisponibile){
        this.codice = codice;
        this.titolo = titolo;
        this.prezzo = prezzo;
        this.quantitaDisponibile = quantitaDisponibile;
    }
    @Override
    public void vendi(int quantita){  
        if (isDisponibile() && quantita <= quantitaDisponibile){
            quantitaDisponibile -= quantita;
        }  
    }
    @Override
    public boolean isDisponibile() {
      if (quantitaDisponibile > 0){
        return true;
      } else { 
        return false;
    }
  }
   @Override
   public void applicaSconto(double percentuale) {
     double sconto = (prezzo * percentuale)/ 100;
      prezzo -= sconto;
   }
   public abstract void mostraDettagli();

    public String getCodice() {
        return codice;
    }public double getPrezzo() {
        return prezzo;
    }public int getQuantitaDisponibile() {
        return quantitaDisponibile;
    }public String getTitolo() {
        return titolo;
    } public void setCodice(String codice) {
        this.codice = codice;
    }public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }public void setQuantitaDisponibile(int quantitaDisponibile) {
        this.quantitaDisponibile = quantitaDisponibile;
    }public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
}
