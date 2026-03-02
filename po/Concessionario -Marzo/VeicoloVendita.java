public class VeicoloVendita extends Veicolo {
   private int garanziaanni;
   private boolean finanziabile;
   private boolean nuovo = true;

   public VeicoloVendita(String targa, String marca, String modello, int annoimmatricolazione, double prezzo,
                          int garanziaanni, boolean finanziabile, boolean nuovo) {

                        super(targa, marca, modello, annoimmatricolazione, prezzo);

                        this.garanziaanni = garanziaanni;
                        this.finanziabile = finanziabile;
                        this.nuovo = nuovo;
   }

   public int getGaranziaanni() {
       return garanziaanni;
   } public boolean finanziabile(){
      return finanziabile;
   } public boolean nuovo(){
      return nuovo;
   }
}
