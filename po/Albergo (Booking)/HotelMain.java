import java.io.FileNotFoundException;
import java.io.IOException;

public class HotelMain {
    public static void main(String[] args) {
        System.out.println("==== SISTEMA ALBERGO ====");

        System.out.println("[Creazione albergo e 5 camere]");
        Albergo albergo = new Albergo("Hotel Bella Vista");

        CameraSingola c1 = new CameraSingola(101);
        CameraSingola c2 = new CameraSingola(102);
        CameraMatrimoniale c3 = new CameraMatrimoniale(201);
        CameraMatrimoniale c4 = new CameraMatrimoniale(202);
        CameraDeLuxe c5 = new CameraDeLuxe(301);

        albergo.aggiungiCamera(c1);
        albergo.aggiungiCamera(c2);
        albergo.aggiungiCamera(c3);
        albergo.aggiungiCamera(c4);
        albergo.aggiungiCamera(c5);

        System.out.println("[Creazione clienti]");
        Cliente cl1 = null, cl2 = null, cl3 = null;
        try {
            cl1 = new Cliente("Mario", "Rossi", "mario@email.com", "3201234567");
            cl2 = new Cliente("Anna", "Bianchi", "anna@email.com", "3331234567");
            cl3 = new Cliente("Giovanni", "Ferrari", "giovanni@email.com", "3209876543");
            new Cliente("Luigi", "Verdi", "luigi.email.com", "3409876543"); // Manca @
        } catch (ClienteNonValidoException e) {
            System.out.println("ERRORE CATTURATO: " + e.getMessage());
        }

        System.out.println("\n[Creazione 3 prenotazioni valide]");
        try {
            if (cl1 != null) {
                albergo.creaPrenotazione(cl1, c1, 2);
            }
            if (cl2 != null) {
                albergo.creaPrenotazione(cl2, c3, 3);
            }
            if (cl3 != null) {
                c5.setScontoLealta(0.10); // Imposta sconto 10%
                albergo.creaPrenotazione(cl3, c5, 4);
            }
        } catch (CameraOccupatException | ClienteNonValidoException e) {
            System.out.println("ERRORE DURANTE PRENOTAZIONE: " + e.getMessage());
        }

        albergo.visualizzaPrenotazioni();

        try {
            // Tenta di prenotare camera occupata
            albergo.creaPrenotazione(cl1, c1, 1);
        } catch (CameraOccupatException e) {
            System.out.println("ERRORE CATTURATO: " + e.getMessage());
        } catch (ClienteNonValidoException e) {
            System.out.println("ERRORE CATTURATO CLIENTE: " + e.getMessage());
        }

        System.out.println("\n[Salvataggio prenotazioni su file]");
        String nomeFile = "prenotazioni.csv";
        try {
            albergo.salvaPrenotazioniSuFile(nomeFile);
            System.out.println("Prenotazioni salvate con successo nel file: " + nomeFile);
        } catch (IOException e) {
            System.out.println("Errore di salvataggio file: " + e.getMessage());
        }

        System.out.println("\n[Caricamento prenotazioni da file]");
        try {
            albergo.caricaPrenotazioniDaFile(nomeFile);
        } catch (FileNotFoundException e) {
            System.out.println("File non trovato: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Errore di caricamento file: " + e.getMessage());
        }

        System.out.println("\n[Visualizzazione dettagli di tutte le camere]");
        albergo.visualizzaTutteCamera();

        System.out.println("==== FINE TEST ====");
    }
}
