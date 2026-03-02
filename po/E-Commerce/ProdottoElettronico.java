public class ProdottoElettronico extends Prodotto implements ISpedibile {
    private int garanzia;
    private double pesoGrammi;
    private String indirizzoSpedizione;

    public ProdottoElettronico(String codice, String descrizione, double prezzo, int garanzia, double pesoGrammi,
            String indirizzoSpedizione) {
        super(codice, descrizione, prezzo);
        this.garanzia = garanzia;
        this.pesoGrammi = pesoGrammi;
        this.indirizzoSpedizione = indirizzoSpedizione;
    }

    public int getGaranzia() {
        return garanzia;
    }

    public void setGaranzia(int garanzia) {
        this.garanzia = garanzia;
    }

    @Override
    public double getPeso() {
        return pesoGrammi;
    }

    @Override
    public String getIndirizzoDiSpedizione() {
        return indirizzoSpedizione;
    }

    @Override
    public String toString() {
        return "ProdottoElettronico { Codice: " + getCodice() + ", Descrizione: '" + getDescrizione() + "', Garanzia: "
                + garanzia + " anni, Prezzo: €" + String.format("%.2f", getPrezzo()) + ", Peso: " + pesoGrammi + "g }";
    }
}
