public class Materiale {
     
    String codice;
    String titolo;
    int annoPubblicazione;
    String genere;
    double prezzo;
    boolean inPrestito;
    
    public Materiale(String codice, String titolo, int annoPubblicazione, String genere, double prezzo){
        this.codice = codice;
        this.titolo = titolo;
        this.annoPubblicazione = annoPubblicazione;
        this.genere = genere;
        this.prezzo = prezzo;
    }
public int getAnnoPubblicazione() {
    return annoPubblicazione;
}public String getCodice() {
    return codice;
}public String getGenere() {
    return genere;
}public double getPrezzo() {
    return prezzo;
}public String getTitolo() {
    return titolo;
}public boolean isInPrestito() {
    return inPrestito;
}

}