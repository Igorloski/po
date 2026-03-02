public class CameraMatrimoniale extends Camera {
    private boolean haBalcone = true;
    private boolean haVasca = true;
    private String tipoLetto = "Matrimoniale";

    public CameraMatrimoniale(int numero) {
        super(numero, 80.0, 2);
    }

    public boolean isHaBalcone() {
        return haBalcone;
    }

    public void setHaBalcone(boolean haBalcone) {
        this.haBalcone = haBalcone;
    }

    public boolean isHaVasca() {
        return haVasca;
    }

    public void setHaVasca(boolean haVasca) {
        this.haVasca = haVasca;
    }

    public String getTipoLetto() {
        return tipoLetto;
    }

    public void setTipoLetto(String tipoLetto) {
        this.tipoLetto = tipoLetto;
    }

    @Override
    public double calcolaCosto(int giorni) {
        double costoBase = prezzo * giorni;
        if (haBalcone && haVasca) {
            costoBase += (costoBase * 0.05); // +5%
        }
        return costoBase;
    }

    @Override
    public void visualizzaDettagli() {
        System.out.println("--- Dettagli Camera Matrimoniale ---");
        System.out.println("Numero Camera: " + numero);
        System.out.println("Prezzo Base: €" + prezzo + "/notte");
        System.out.println("Ospiti Max: " + maxOspiti);
        System.out.println("Tipo Letto: " + tipoLetto);
        System.out.println("Servizi Inclusi: WiFi, TV, Bagno privato, Minibar");
        System.out.println("Balcone: " + (haBalcone ? "Sì" : "No"));
        System.out.println("Vasca da Bagno: " + (haVasca ? "Sì" : "No"));
        System.out.println("------------------------------------");
    }

    @Override
    public String toString() {
        return String.format("[Matrimoniale - Camera N. %d] - €%.0f/notte - Ospiti: 2 - Letto: %s", numero, prezzo,
                tipoLetto);
    }
}
