public class Main {
    public static void main(String[] args) {
        GestorePalestra gestore = new GestorePalestra();

        try {
            // Carica corsi da file
            gestore.caricaCorsi("corsi.csv");

            // Prenota alcuni clienti
            gestore.prenotaCliente("Spinning", "Marco Bianchi");
            gestore.prenotaCliente("Hatha Yoga", "Sara Rossi");

            // Genera report
            gestore.generaReport("statistiche.csv");

            // Mostra info corsi
            gestore.mostraCorsiDisponibili();

        } catch (CorsoNonTrovatoException | PostiEsauritiException | FileFormatoException e) {
            System.err.println("Errore: " + e.getMessage());
        }
    }
}
