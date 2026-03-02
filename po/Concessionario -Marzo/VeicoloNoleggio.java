public class VeicoloNoleggio extends Veicolo {
    private double tariffagiornaliera;
    private double cauzione;
    private boolean assicurazione;

    public VeicoloNoleggio(String targa, String marca, String modello, int annoimmatricolazione, double prezzo,
                          double tariffagiornaliera, double cauzione, boolean assicurazione) {

                        super(targa, marca, modello, annoimmatricolazione, prezzo);

                        this.tariffagiornaliera = tariffagiornaliera;
                        this.cauzione = cauzione;
                        this.assicurazione = assicurazione;
     }

     public double getTariffagiornaliera() {
         return tariffagiornaliera;
     } public double getCauzione() {
         return cauzione;
     } public boolean getassicurazione() {
      return assicurazione;
     }
    
}
