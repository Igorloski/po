import java.io.*;

public class Main {

    public static void main(String[] args) {
        System.out.println("==== NEGOZIO VIDEOGIOCHI ====\n");

        // 1. Creazione negozio
        Negozio negozio = new Negozio("GameWorld");

        // 2. Creazione prodotti
        System.out.println("[Creazione negozio e 5 prodotti]");
        Videogioco gioco1 = new Videogioco("VG001", "The Last of Us Part II", 69.99, 5, "PlayStation 5", "Azione",
                false);
        Videogioco gioco2 = new Videogioco("VG002", "FIFA 23", 39.99, 3, "PlayStation 5", "Sport", true);
        Console console1 = new Console("CN001", "PlayStation 5 Digital", 449.99, 2, "Sony", "PS5 Digital", 825);
        Console console2 = new Console("CN002", "Xbox Series S", 299.99, 4, "Microsoft", "Series S", 512);
        Accessorio acc1 = new Accessorio("AC001", "Controller DualSense", 69.99, 10, "Controller", "PlayStation", true);

        negozio.aggiungiProdotto(gioco1);
        negozio.aggiungiProdotto(gioco2);
        negozio.aggiungiProdotto(console1);
        negozio.aggiungiProdotto(console2);
        negozio.aggiungiProdotto(acc1);
        System.out.println("Prodotti aggiunti al catalogo.\n");

        // 3. Creazione clienti
        System.out.println("[Creazione clienti]");
        Cliente cliente1 = null;
        Cliente cliente2 = null;
        Cliente cliente3 = null;

        try {
            cliente1 = new Cliente("Marco", "Rossi", "marco@email.com", "FEDELTA001");
            System.out.println("Cliente 1 creato: " + cliente1);
        } catch (ClienteNonValidoException e) {
            System.out.println("ERRORE: " + e.getMessage());
        }

        try {
            cliente2 = new Cliente("Laura", "Bianchi", "laura@email.com", "FEDELTA002");
            System.out.println("Cliente 2 creato: " + cliente2);
        } catch (ClienteNonValidoException e) {
            System.out.println("ERRORE: " + e.getMessage());
        }

        // Cliente non valido - email senza @
        try {
            cliente3 = new Cliente("Paolo", "Verdi", "paoloemail.com", "FEDELTA003");
            System.out.println("Cliente 3 creato: " + cliente3);
        } catch (ClienteNonValidoException e) {
            System.out.println("ERRORE CATTURATO: " + e.getMessage());
        }
        System.out.println();

        // 4. Applicazione sconti
        System.out.println("[Applicazione sconti]");
        gioco1.applicaSconto(20.0);
        System.out.println("Sconto 20% applicato a: " + gioco1.getTitolo() + " - Nuovo prezzo: €" +
                String.format("%.2f", gioco1.getPrezzo()));

        console1.applicaSconto(15.0);
        System.out.println("Sconto 15% richiesto per: " + console1.getTitolo() +
                " (limitato al 10% massimo) - Nuovo prezzo: €" +
                String.format("%.2f", console1.getPrezzo()));
        System.out.println();

        // 5. Creazione vendite valide
        System.out.println("[Creazione 3 vendite valide]");
        try {
            negozio.creaVendita(cliente1, gioco1, 1);
            System.out.println("Vendita 1: Marco Rossi - " + gioco1.getTitolo() + " x1 - €" +
                    String.format("%.2f", gioco1.getPrezzo()));
        } catch (Exception e) {
            System.out.println("ERRORE: " + e.getMessage());
        }

        try {
            negozio.creaVendita(cliente2, console1, 1);
            System.out.println("Vendita 2: Laura Bianchi - " + console1.getTitolo() + " x1 - €" +
                    String.format("%.2f", console1.getPrezzo()));
        } catch (Exception e) {
            System.out.println("ERRORE: " + e.getMessage());
        }

        try {
            negozio.creaVendita(cliente1, acc1, 2);
            System.out.println("Vendita 3: Marco Rossi - " + acc1.getTitolo() + " x2 - €" +
                    String.format("%.2f", acc1.getPrezzo() * 2));
        } catch (Exception e) {
            System.out.println("ERRORE: " + e.getMessage());
        }
        System.out.println();

        // 6. Tentativo vendita con quantità non disponibile
        System.out.println("[Tentativo vendita con quantità eccessiva]");
        try {
            negozio.creaVendita(cliente2, gioco1, 10);
        } catch (QuantitaNonDisponibileException e) {
            System.out.println("ERRORE CATTURATO: " + e.getMessage());
        } catch (ClienteNonValidoException e) {
            System.out.println("ERRORE: " + e.getMessage());
        }
        System.out.println();

        // 7. Salvataggio vendite su file
        System.out.println("[Salvataggio vendite su file]");
        try {
            negozio.salvaVenditeSuFile("vendite.csv");
            System.out.println("Vendite salvate con successo su vendite.csv");
        } catch (IOException e) {
            System.out.println("ERRORE nel salvataggio: " + e.getMessage());
        }
        System.out.println();

        // 8. Caricamento vendite da file
        System.out.println("[Caricamento vendite da file]");
        try {
            negozio.caricaVenditeDaFile("vendite.csv");
            System.out.println("Vendite caricate con successo da vendite.csv");
        } catch (FileNotFoundException e) {
            System.out.println("ERRORE: File non trovato - " + e.getMessage());
        } catch (IOException e) {
            System.out.println("ERRORE nella lettura: " + e.getMessage());
        }
        System.out.println();

        // 9. Visualizzazione tutte le vendite
        System.out.println("[Visualizzazione vendite]");
        negozio.visualizzaVendite();
        System.out.println();

        // 10. Visualizzazione tutti i prodotti (polimorfismo)
        System.out.println("[Visualizzazione dettagli di tutti i prodotti - POLIMORFISMO]");
        negozio.visualizzaTuttiProdotti();

        System.out.println("\n==== FINE TEST ====");
    }
}
