public class OrdineNonTrovatoException extends Exception {

    public OrdineNonTrovatoException(String codiceOrdine){

         super("Ordine con codice" + codiceOrdine + "non trovato nel sistema"); 

    }
    
}
