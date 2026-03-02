import java.time.LocalDate;

public class BibliotecaTest {

    public static void main(String[] args) {
        System.out.println("=== INIZIO TEST SISTEMA BIBLIOTECA ===");

        Catalogo catalogo = new Catalogo();
        GestioneTransazioni gestioneTransazioni = new GestioneTransazioni();

        // ---------------------------------------------------------
        // PUNTO 1: Aggiunta di materiali al Catalogo
        // ---------------------------------------------------------
        System.out.println("\n--- 1. Creazione e Aggiunta Materiali ---");
        MaterialeCartaceo libro1 = new MaterialeCartaceo("B001", "Il Nome della Rosa", 1980, "Storico", 12.90, "Umberto Eco", 512, "9788845240798");
        MaterialeCartaceo libro2 = new MaterialeCartaceo("B002", "Neuromante", 1984, "Fantascienza", 10.50, "William Gibson", 320, "9788804668359");
        MaterialeDigitale audio1 = new MaterialeDigitale("D101", "Lo Hobbit", 1937, "Fantasy", 7.99, "EPUB", 2.3, false);
        MaterialeDigitale audio2 = new MaterialeDigitale("D102", "Dark Side of the Moon", 1973, "Musica", 9.99, "MP3", 120.0, true);

        catalogo.aggiungirisorse(libro1);
        catalogo.aggiungirisorse(libro2);
        catalogo.aggiungirisorse(audio1);
        catalogo.aggiungirisorse(audio2);

        // ---------------------------------------------------------
        // PUNTO 2: Salvataggio e caricamento catalogo (e test FormatoFileException)
        // ---------------------------------------------------------
        System.out.println("\n--- 2. Salvataggio e Caricamento Catalogo ---");
        try {
            catalogo.salva("materiali.txt"); // Genera il file come da traccia
            System.out.println("Catalogo salvato con successo in materiali.txt");
            
            catalogo.carica("materiali.txt");
            System.out.println("Catalogo caricato con successo da materiali.txt");
            
            // PUNTO 6 (Parziale): Verifica FormatoFileException
            // Simuliamo il caricamento di un file che non esiste o è corrotto
            catalogo.carica("file_corrotto.txt"); 
        } catch (Exception e) {
            System.err.println("Errore generico su file: " + e.getMessage());
        }

        // ---------------------------------------------------------
        // PUNTO 3: Creazione di prestiti e vendite (Date esatte della traccia)
        // ---------------------------------------------------------
        System.out.println("\n--- 3. Creazione Prestiti e Vendite ---");
        try {
            LocalDate dataTransazionePrestito = LocalDate.of(2025, 7, 1);
            LocalDate inizioPrestito = LocalDate.of(2025, 7, 1);
            LocalDate finePrestito = LocalDate.of(2025, 7, 15);
            Prestito prestito1 = new Prestito(dataTransazionePrestito, "Anna Verdi", libro1, inizioPrestito, finePrestito, 0.50);
            gestioneTransazioni.aggiungiPrestito(prestito1);
            System.out.println("Registrato prestito per: " + libro1.getTitolo());

            LocalDate dataVendita = LocalDate.of(2025, 7, 3);
            Vendita vendita1 = new Vendita(dataVendita, "Luca Bianchi", audio2, 1.50, "Carta di credito", 8.49);
            gestioneTransazioni.aggiungiVendita(vendita1);
            System.out.println("Registrata vendita per: " + audio2.getTitolo());

            // ---------------------------------------------------------
            // PUNTO 6 (Parziale): Verifica MaterialeNonDisponibileException
            // ---------------------------------------------------------
            LocalDate dataTransazioneImpossibile = LocalDate.of(2025, 7, 2);
    LocalDate inizioPrestitoImpossibile = LocalDate.of(2025, 7, 2);
    LocalDate finePrestitoImpossibile = LocalDate.of(2025, 7, 10);
    
    // Passiamo i 6 parametri anche qui
    Prestito prestitoImpossibile = new Prestito(dataTransazioneImpossibile, "Mario Rossi", libro1, inizioPrestitoImpossibile, finePrestitoImpossibile, 0.50);
    gestioneTransazioni.aggiungiPrestito(prestitoImpossibile);
        } catch (MaterialeNonDisponibileException e) {
            System.err.println("ECCEZIONE CATTURATA (Disponibilità): " + e.getMessage());
        }

        // ---------------------------------------------------------
        // PUNTO 4: Calcolo delle statistiche
        // ---------------------------------------------------------
        System.out.println("\n--- 4. Statistiche Attuali ---");
        System.out.println("Prestiti attivi: " + gestioneTransazioni.PrestitiAttivi());
        System.out.println("Prestiti conclusi: " + gestioneTransazioni.PrestitiConclusi());
        System.out.println("Materiali venduti: " + gestioneTransazioni.MaterialiVenduti());
        System.out.println("Incasso vendite: " + gestioneTransazioni.IncassoVendite() + "€");
        System.out.println("Materiale più richiesto: " + gestioneTransazioni.Materialepiurichiesto());

        // ---------------------------------------------------------
        // PUNTO 5: Salvataggio log transazioni
        // ---------------------------------------------------------
        System.out.println("\n--- 5. Salvataggio Log Transazioni ---");
        // Nota: Nel tuo metodo salva() di GestioneTransazioni, assicurati di scrivere 
        // anche il blocco "STATISTICHE:" alla fine del file per replicare esattamente l'output richiesto.
        gestioneTransazioni.salva("transazioni.txt");
        System.out.println("Transazioni e statistiche salvate in transazioni.txt");

        System.out.println("\n=== FINE TEST ===");
    }
}