public class MaterialeDigitale extends Materiale {
    String formato; //PDF, EPUB, MP3, MP4…
    double dimensioniMB;
    boolean drm;

    public MaterialeDigitale(String codice, String titolo, int annoPubblicazione, String genere, double prezzo,
         String formato, double dimensioniMB, boolean drm){
            super(codice, titolo, annoPubblicazione, genere, prezzo);

            this.formato = formato;
            this.dimensioniMB = dimensioniMB;
            this.drm = drm;
         }

    public String getFormato() {
        return formato;
    }public double getDimensioniMB() {
        return dimensioniMB;
    }public boolean getdrm(){
        return drm;
    }
    
}
