public class Automobile extends Veicolo {
    private int numeroPosti;
    private String tipologia;

    public Automobile(String targa, String marca, String modello, int annoImmatricolazione,
            double costoNoleggioGiornaliero, int numeroPosti, String tipologia) throws TargaInvalidaException {
        super(targa, marca, modello, annoImmatricolazione, costoNoleggioGiornaliero);
        this.numeroPosti = numeroPosti;
        this.tipologia = tipologia;
    }

    @Override
    public double calcolaCostoNoleggio(int giorni) {
        double totale = costoNoleggioGiornaliero * giorni;
        if (giorni > 7) {
            totale -= (totale * 0.10); // Sconto del 10% se >7 giorni
        }
        return totale;
    }

    @Override
    public boolean necessitaManutenzione() {
        return annoImmatricolazione < 2020;
    }

    @Override
    public String toString() {
        return "[Automobile] " + super.toString() + String.format(", Posti: %d, Tipologia: %s", numeroPosti, tipologia);
    }
}
