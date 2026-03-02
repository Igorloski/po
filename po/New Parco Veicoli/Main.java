public class Main {
    public static void main(String[] args) {
        GestioneParcoVeicoli gestore = new GestioneParcoVeicoli();

        System.out.println("Inizio Caricamento da file: veicoli.csv");
        gestore.caricaVeicoliDaFile("veicoli.csv");

        System.out.println("\n--- Veicoli Caricati nel Parco ---");
        gestore.stampaVeicoli();

        System.out.println("\n--- Calcolo del Costo per un Noleggio di 10 Giorni ---");
        for (Veicolo v : gestore.getParcoVeicoli()) {
            double costo10Giorni = v.calcolaCostoNoleggio(10);
            System.out.println(String.format("Veicolo: %s (%s) -> Costo Totale (10gg): %.2f€",
                    v.getTarga(),
                    v.getClass().getSimpleName(),
                    costo10Giorni));
        }

        System.out.println("\n--- Salvataggio Report Manutenzioni ---");
        gestore.salvaManutenzioniSuFile("manutenzioni.txt");

        System.out.println("\nEsecuzione completata.");
    }
}
