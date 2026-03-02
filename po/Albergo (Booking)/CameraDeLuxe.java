public class CameraDeLuxe extends Camera {
    private boolean haTerrazza = true;
    private boolean haJacuzzi = true;
    private boolean haKitchenette = true;
    private double scontoLealta = 0.0;

    public CameraDeLuxe(int numero) {
        super(numero, 150.0, 4);
    }

    public boolean isHaTerrazza() {
        return haTerrazza;
    }

    public void setHaTerrazza(boolean haTerrazza) {
        this.haTerrazza = haTerrazza;
    }

    public boolean isHaJacuzzi() {
        return haJacuzzi;
    }

    public void setHaJacuzzi(boolean haJacuzzi) {
        this.haJacuzzi = haJacuzzi;
    }

    public boolean isHaKitchenette() {
        return haKitchenette;
    }

    public void setHaKitchenette(boolean haKitchenette) {
        this.haKitchenette = haKitchenette;
    }

    public double getScontoLealta() {
        return scontoLealta;
    }

    public void setScontoLealta(double scontoLealta) {
        if (scontoLealta >= 0.0 && scontoLealta <= 0.15) {
            this.scontoLealta = scontoLealta;
        } else {
            System.err.println("Errore: lo sconto deve essere tra 0.0 e 0.15.");
        }
    }

    @Override
    public double calcolaCosto(int giorni) {
        double supplementi = 0.0;
        if (haTerrazza && haJacuzzi) {
            supplementi += prezzo * 0.15;
        }
        if (haKitchenette) {
            supplementi += prezzo * 0.10;
        }

        double totale = (prezzo + supplementi) * giorni;
        return totale * (1 - scontoLealta);
    }

    @Override
    public void visualizzaDettagli() {
        System.out.println("--- Dettagli Camera DeLuxe ---");
        System.out.println("Numero Camera: " + numero);
        System.out.println("Prezzo Base: €" + prezzo + "/notte");
        System.out.println("Ospiti Max: " + maxOspiti);
        System.out.println(
                "Servizi Esclusivi: WiFi premium, TV smart, Bagno privato, Minibar, Frigobar, Cassaforte, Accappatoio premium");
        System.out.println("Terrazza vista: " + (haTerrazza ? "Sì" : "No"));
        System.out.println("Jacuzzi: " + (haJacuzzi ? "Sì" : "No"));
        System.out.println("Kitchenette: " + (haKitchenette ? "Sì" : "No"));
        if (scontoLealta > 0) {
            System.out.println("Sconto applicato: " + (scontoLealta * 100) + "%");
        }
        System.out.println("------------------------------");
    }

    @Override
    public String toString() {
        return String.format("[DeLuxe - Camera N. %d] - €%.0f/notte - Ospiti: 4 - Terrazza: %s - Jacuzzi: %s",
                numero, prezzo, (haTerrazza ? "Sì" : "No"), (haJacuzzi ? "Sì" : "No"));
    }
}
