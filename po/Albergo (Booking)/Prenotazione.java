import java.time.LocalDate;

public class Prenotazione {
    private Cliente cliente;
    private Camera camera;
    private LocalDate dataInizio;
    private LocalDate dataFine;
    private int giorni;
    private double costoTotale;

    public Prenotazione(Cliente cliente, Camera camera, int giorni) {
        this.cliente = cliente;
        this.camera = camera;
        this.giorni = giorni;
        this.dataInizio = LocalDate.now();
        this.dataFine = this.dataInizio.plusDays(giorni);
        this.costoTotale = camera.calcolaCosto(giorni);
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Camera getCamera() {
        return camera;
    }

    public LocalDate getDataInizio() {
        return dataInizio;
    }

    public LocalDate getDataFine() {
        return dataFine;
    }

    public int getGiorni() {
        return giorni;
    }

    public double getCostoTotale() {
        return costoTotale;
    }

    public String toFileString() {
        // Formato: Cliente,Camera,DataInizio,DataFine,GiorniPrenotati,CostoTotale
        return String.format("%s %s,%s,%s,%s,%d,%.2f",
                cliente.getNome(), cliente.getCognome(),
                camera.getClass().getSimpleName() + " N." + camera.getNumero(),
                dataInizio.toString(),
                dataFine.toString(),
                giorni,
                costoTotale);
    }

    @Override
    public String toString() {
        // Formato richiesto nel test: "Prenotazione: Mario Rossi - Camera Singola N. X
        // - €100 per 2 giorni"
        String tipoCamera = camera.getClass().getSimpleName().replace("Camera", "Camera ");
        String extras = "";
        if (camera instanceof CameraDeLuxe) {
            CameraDeLuxe cd = (CameraDeLuxe) camera;
            if (cd.getScontoLealta() > 0) {
                extras = String.format(" (con sconto %.0f%%)", cd.getScontoLealta() * 100);
            }
        }
        return String.format("%s %s - %s N. %d - €%.0f per %d giorni%s",
                cliente.getNome(), cliente.getCognome(),
                tipoCamera, camera.getNumero(),
                costoTotale, giorni, extras);
    }
}
