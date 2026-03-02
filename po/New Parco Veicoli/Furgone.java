public class Furgone extends Veicolo {
    private double capacitaCaricoKg;

    public Furgone(String targa, String marca, String modello, int annoImmatricolazione,
            double costoNoleggioGiornaliero, double capacitaCaricoKg) throws TargaInvalidaException {
        super(targa, marca, modello, annoImmatricolazione, costoNoleggioGiornaliero);
        this.capacitaCaricoKg = capacitaCaricoKg;
    }

    @Override
    public double calcolaCostoNoleggio(int giorni) {
        double totale = costoNoleggioGiornaliero * giorni;
        totale += (giorni * 20.50); // Supplemento fisso per giorno
        return totale;
    }

    @Override
    public boolean necessitaManutenzione() {
        return capacitaCaricoKg > 1000;
    }

    @Override
    public String toString() {
        return "[Furgone] " + super.toString() + String.format(", Capacità Carico: %.2f kg", capacitaCaricoKg);
    }
}
