public class MaterialeCartaceo extends Materiale{
    String autore;
    int numeroPagine;
    String ISBN;

    public MaterialeCartaceo(String codice, String titolo, int annoPubblicazione, String genere, double prezzo,
         String autore, int numeroPagine,String ISBN){
            super(codice, titolo, annoPubblicazione, genere, prezzo);
            this.autore = autore;
            this.numeroPagine = numeroPagine;
            this.ISBN = ISBN;
         }

    public String getAutore() {
        return autore;
    }public int getNumeroPagine() {
        return numeroPagine;
    }public String getISBN() {
        return ISBN;
    }
}
