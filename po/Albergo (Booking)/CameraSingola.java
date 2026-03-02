public class CameraSingola extends Camera {
    private boolean haAria = true;
    private int numeroFinestre = 1;

    public CameraSingola(int numero) {
        super(numero, 50.0, 1);
    }

    public boolean isHaAria() {
        return haAria;
    }

    public void setHaAria(boolean haAria) {
        this.haAria = haAria;
    }

    public int getNumeroFinestre() {
        return numeroFinestre;
    }

    public void setNumeroFinestre(int numeroFinestre) {
        this.numeroFinestre = numeroFinestre;
    }

    @Override
    public double calcolaCosto(int giorni) {
        return prezzo * giorni;
    }

    @Override
    public void visualizzaDettagli() {
        System.out.println("--- Dettagli Camera Singola ---");
        System.out.println("Numero Camera: " + numero);
        System.out.println("Prezzo Base: €" + prezzo + "/notte");
        System.out.println("Ospiti Max: " + maxOspiti);
        System.out.println("Servizi Inclusi: WiFi, TV, Bagno privato");
        System.out.println("Aria Condizionata: " + (haAria ? "Sì" : "No"));
        System.out.println("Numero Finestre: " + numeroFinestre);
        System.out.println("-------------------------------");
    }

    @Override
    public String toString() {
        return String.format("[Singola - Camera N. %d] - €%.0f/notte - Ospiti: 1", numero, prezzo);
    }
}
