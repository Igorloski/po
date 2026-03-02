public abstract class Veicolo{
    protected String targa;
    protected String marca;
    protected String modello;
    protected int annoimmatricolazione;
    protected double prezzo;

    public Veicolo(String targa, String marca, String modello, int annoimmatricolazione, double prezzo){
            this.targa = targa;
            this.marca = marca;
            this.modello = modello;
            this.annoimmatricolazione = annoimmatricolazione;
            this.prezzo = prezzo;
    }

    public int getAnnoimmatricolazione() {
        return annoimmatricolazione;
    }public String getMarca() {
        return marca;
    }public String getModello() {
        return modello;
    }public double getPrezzo() {
        return prezzo;
    }public String getTarga() {
        return targa;
    }
}
