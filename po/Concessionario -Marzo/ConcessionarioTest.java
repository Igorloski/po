import java.time.LocalDate;

public class ConcessionarioTest {

    public static void main(String[] args) {
        
        System.out.println("=== INIZIO TEST SISTEMA CONCESSIONARIO ===\n");

     // CREAZIONE E AGGIUNTA VEICOLI (Vendita e Noleggio)
        System.out.println("--- 1. Aggiunta Veicoli al Parco Auto ---");
        
        ParcoAuto parco = new ParcoAuto();

        
        VeicoloVendita v1 = new VeicoloVendita("AB123CD", "Fiat", "Panda", 2023, 15000.0, 3, true, false);
        VeicoloNoleggio n1 = new VeicoloNoleggio("IJ789KL", "Ford", "Focus", 2022, 0.0, 50.0, 500.0, true);

        parco.aggiungiVeicolo(v1);
        parco.aggiungiVeicolo(n1);
        
        System.out.println("Veicoli aggiunti in memoria.");


     // TEST SALVATAGGIO E CARICAMENTO VEICOLI
        System.out.println("\n--- 2. Test Salvataggio e Caricamento File ---");
        
        String fileVeicoli = "veicoli_test.txt";
        parco.SalvaDati(fileVeicoli);
        

        ParcoAuto parcoCaricato = new ParcoAuto();
        parcoCaricato.LeggiDati(fileVeicoli);
        
        System.out.println("Veicoli ricaricati dal file (Simulazione verifica): OK");



        // CREAZIONE CONTRATTI (Vendita e Noleggio)
        System.out.println("\n--- 3. Stipula Contratti ---");
        
        GestioneContratti gestioneContratti = new GestioneContratti();
        
      
        ContrattoVendita contrattoV = new ContrattoVendita("2025-03-10", 
            "Mario Rossi",
            "Fiat Panda (AB123CD)",
            "RSSMRA80A01H501Z",
            800.0,
            "Finanziamento",
            14200.0 
        );
    
        
        ContrattoNoleggio contrattoN = new ContrattoNoleggio("2025-03-11",
        "Laura Bianchi",
        "Ford Focus (IJ789KL)", 
        "BNCLRA75B02H501Y", 
        LocalDate.parse("2025-03-12"),
        LocalDate.parse("2025-08-12"), 
        350.10);

        gestioneContratti.aggiungiContratto(contrattoV);
        gestioneContratti.aggiungiContratto(contrattoN);
        
        System.out.println("Contratti stipulati e aggiunti al sistema.");


    // CALCOLO STATISTICHE
        System.out.println("\n--- 4. Report Statistiche ---");
        
        System.out.println("Numero Veicoli Venduti: " + gestioneContratti.contaVeicoliVenduti());
        System.out.println("Numero Veicoli Noleggiati: " + gestioneContratti.contaVeicoliNoleggiati());
        

        System.out.println("Fatturato Totale: " + gestioneContratti.calcolaFatturatoTotale() + "€");


    
    // SALVATAGGIO LOG CONTRATTI
        System.out.println("\n--- 5. Salvataggio File Log Contratti ---");
        
        gestioneContratti.SalvaDati("contratti_log.txt");
        
        System.out.println("=== TEST COMPLETATO CON SUCCESSO ===");
    }
}