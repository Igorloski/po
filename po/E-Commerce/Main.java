public class Main {
    public static void main(String[] args) {
        System.out.println("=== Inizializzazione Sistema E-Commerce ===\n");

        // Creazione di istanze delle classi Libro e ProdottoElettronico
        Libro libro1 = new Libro("L001", "1984 - George Orwell", 15.00, "George Orwell", 0.8,
                "Via Roma 1, Milano, Italia");
        Libro libro2 = new Libro("L002", "Il Signore degli Anelli", 25.00, "J.R.R. Tolkien", 1.2,
                "Via Roma 1, Milano, Italia");
        ProdottoElettronico smartphone = new ProdottoElettronico("E001", "Smartphone Android", 400.00, 2, 200.0,
                "Via Milano 10, Torino, Italia");
        ProdottoElettronico cuffie = new ProdottoElettronico("E002", "Cuffie Wireless", 60.00, 1, 150.0,
                "Via Milano 10, Torino, Italia");

        // Test espliciti dei metodi di interfaccia (getPeso) per verificare la
        // specifica
        System.out.println("Test metodi interfaccia ISpedibile:");
        System.out.println("Peso di '" + libro1.getDescrizione() + "': " + libro1.getPeso() + " kg");
        System.out.println("Peso di '" + smartphone.getDescrizione() + "': " + smartphone.getPeso() + " grammi");
        System.out.println();

        // Creazione del Carrello
        Carrello carrello = new Carrello();

        // Aggiunta prodotti
        carrello.aggiungiProdotto(libro1);
        carrello.aggiungiProdotto(libro2);
        carrello.aggiungiProdotto(smartphone);
        carrello.aggiungiProdotto(cuffie);

        // Stampa il riepilogo che calcola il totale con sconti
        carrello.stampaRiepilogo();

        // Rimuovere un prodotto e ricalcolare
        System.out.println("Rimozione di un prodotto...");
        carrello.rimuoviProdotto(libro2);

        // Stampare di nuovo per confermare
        carrello.stampaRiepilogo();
    }
}
