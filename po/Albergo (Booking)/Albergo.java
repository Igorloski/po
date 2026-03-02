import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Albergo {
    private String nome;
    private List<Camera> camere;
    private List<Prenotazione> prenotazioni;

    public Albergo(String nome) {
        this.nome = nome;
        this.camere = new ArrayList<>();
        this.prenotazioni = new ArrayList<>();
    }

    public void aggiungiCamera(Camera c) {
        if (c != null) {
            camere.add(c);
        }
    }

    public Camera cercaCameraDisponibile(int ospiti) {
        for (Camera camera : camere) {
            if (camera.isDisponibile() && camera.getMaxOspiti() >= ospiti) {
                return camera;
            }
        }
        return null;
    }

    public void creaPrenotazione(Cliente c, Camera cam, int giorni)
            throws CameraOccupatException, ClienteNonValidoException {
        if (c == null) {
            throw new ClienteNonValidoException("Errore: cliente non può essere nullo", "CLIENTE");
        }
        if (cam == null) {
            throw new IllegalArgumentException("Errore: la camera specificata è nulla");
        }
        if (giorni <= 0) {
            throw new IllegalArgumentException("Errore: il numero di giorni deve essere maggiore di 0");
        }

        // Questo invocherà il metodo polimorfo che controlla e aggiorna lo stato o
        // lancia eccezioni
        cam.prenota(c);

        Prenotazione nuovaPrenotazione = new Prenotazione(c, cam, giorni);
        prenotazioni.add(nuovaPrenotazione);
    }

    public void salvaPrenotazioniSuFile(String nomeFile) throws IOException {
        try (PrintWriter writer = new PrintWriter(new FileWriter(nomeFile))) {
            writer.println("Cliente,Camera,DataInizio,DataFine,GiorniPrenotati,CostoTotale");
            for (Prenotazione p : prenotazioni) {
                writer.println(p.toFileString());
            }
        }
    }

    public void caricaPrenotazioniDaFile(String nomeFile) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(nomeFile))) {
            String line;
            boolean firstLine = true;
            System.out.println("--- Prenotazioni Caricate da File ---");
            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue; // salta l'intestazione
                }
                System.out.println(line);
            }
            System.out.println("-------------------------------------");
        }
    }

    public void visualizzaPrenotazioni() {
        System.out.println("--- Lista Prenotazioni ---");
        for (int i = 0; i < prenotazioni.size(); i++) {
            System.out.println("Prenotazione " + (i + 1) + ": " + prenotazioni.get(i).toString());
        }
        System.out.println("--------------------------");
    }

    public void visualizzaTutteCamera() {
        System.out.println("--- Elenco Camere " + nome + " ---");
        for (Camera c : camere) {
            c.visualizzaDettagli();
            System.out.println();
        }
    }
}
