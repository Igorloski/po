public abstract class Veicolo implements Manutenibile {
    protected String targa;
    protected String marca;
    protected String modello;
    protected int annoImmatricolazione;
    protected double costoNoleggioGiornaliero;
    protected boolean inManutenzione;

    public Veicolo(String targa, String marca, String modello, int annoImmatricolazione,
            double costoNoleggioGiornaliero) throws TargaInvalidaException {
        String regexTarga = "^[a-zA-Z0-9]{7}$";
        if (!targa.matches(regexTarga)) {
            throw new TargaInvalidaException("Targa non valida: " + targa);
        }

        this.targa = targa;
        this.marca = marca;
        this.modello = modello;
        this.annoImmatricolazione = annoImmatricolazione;
        this.costoNoleggioGiornaliero = costoNoleggioGiornaliero;
        this.inManutenzione = false;
    }

    public String getTarga() {
        return targa;
    }

    public String getMarca() {
        return marca;
    }

    public String getModello() {
        return modello;
    }

    public int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }

    public double getCostoNoleggioGiornaliero() {
        return costoNoleggioGiornaliero;
    }

    public boolean isInManutenzione() {
        return inManutenzione;
    }

    public abstract double calcolaCostoNoleggio(int giorni);

    @Override
    public void eseguiManutenzione() {
        this.inManutenzione = true;
    }

    @Override
    public String toString() {
        return String.format("Targa: %s, Marca: %s, Modello: %s, Anno: %d, Costo/g: %.2f€, In Manutenzione: %b",
                targa, marca, modello, annoImmatricolazione, costoNoleggioGiornaliero, inManutenzione);
    }
}
