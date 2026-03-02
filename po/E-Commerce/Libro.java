public class Libro extends Prodotto implements ISpedibile {
    private String autore;
    private double pesoKg;
    private String indirizzoSpedizione;

    public Libro(String codice, String descrizione, double prezzo, String autore, double pesoKg,
            String indirizzoSpedizione) {
        super(codice, descrizione, prezzo);
        this.autore = autore;
        this.pesoKg = pesoKg;
        this.indirizzoSpedizione = indirizzoSpedizione;
    }

    public String getAutore() {
        return autore;
    }

    public void setAutore(String autore) {
        this.autore = autore;
    }

    @Override
    public double getPeso() {
        return pesoKg;
    }

    @Override
    public String getIndirizzoDiSpedizione() {
        return indirizzoSpedizione;
    }

    @Override
    public String toString() {
        return "Libro { Codice: " + getCodice() + ", Descrizione: '" + getDescrizione() + "', Autore: '" + autore
                + "', Prezzo: €" + String.format("%.2f", getPrezzo()) + ", Peso: " + pesoKg + "kg }";
    }
}
