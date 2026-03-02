import java.io.IOException;

public class TestAlfonsinoDelivery {
    
     public static void main(String[] args){

        System.out.println("---Benvenuto su ALFONSINO DELIVERY----");
        AlfonsinoDelivery alfonsinoNapoli = new AlfonsinoDelivery("NAPOLI");
        //ISTANZA ALFONSINODELIVERY
        try{

          OrdineCibo o1 = new OrdineCibo("ORD-001", "Via Toledo 10", 10, 
                       15.50, "Pizzeria Da Michele", 15, false );
          OrdineCibo o2 = new OrdineCibo("ORD-002", "Via Diego 10", 30, 
                                155.20, "Crazy Pizza", 2, true );
          OrdineSpesa o3 = new OrdineSpesa("ORD-003", "Via Armango 80", 12, 18.90,
                                       "Lidl", 1, false);
          OrdineSpesa o4 = new OrdineSpesa("ORD-004", "Via Diego 78", 90, 179.99,
                                        "Famila", 10, true);
          OrdineFarmacia o5 = new OrdineFarmacia("ORD-005", "Via Roma 10", 25, 50.50,
                                          "Farmacia1", false, true);
          OrdineFarmacia o6 = new OrdineFarmacia("ORD-006", "Via Ferrante 10", 5, 5.50,
                                          "Farmacia2", false, false);


             alfonsinoNapoli.registraOrdine(o1);
             alfonsinoNapoli.registraOrdine(o2);
             alfonsinoNapoli.registraOrdine(o3);
             alfonsinoNapoli.registraOrdine(o4);
             alfonsinoNapoli.registraOrdine(o5);
             alfonsinoNapoli.registraOrdine(o6);

             alfonsinoNapoli.stampaOrdini();
        }catch (Exception e) {
    System.out.println("Errore generico: " + e.getMessage());
} try {
    // 3. Salva su file
    System.out.println("Salvataggio ordini su file...");
    alfonsinoNapoli.salvaSuFile("ordini_alfonsino.txt");

} catch (IOException e) {
    System.out.println("Errore gestione file: " + e.getMessage());
} try {
            System.out.println("\n--- Test Consegna Ordine ---");
            alfonsinoNapoli.avviaConsegnaOrdine("ORD-002"); // Questo esiste
            
            // Provo a consegnare un ordine finto per vedere se cattura l'errore
            alfonsinoNapoli.avviaConsegnaOrdine("ORD-FANTASMA"); 

        } catch (OrdineNonTrovatoException e) {
            System.out.println("OTTIMO! Ho catturato l'errore: " + e.getMessage());
        } catch (OrdineNonModificabileException e) {
            System.out.println("Errore stato ordine: " + e.getMessage());
        }
       
        double Scontrino = alfonsinoNapoli.calcolaFatturatoTotale();

        // ---Stampa Finale ---
        System.out.println("\n--- Riepilogo Finale ---");
        alfonsinoNapoli.stampaOrdini();
        System.out.println("\n--- Scontrino Finale ---");
        System.out.println("\n---" + Scontrino + "---");
    } 
}



    
     

