public class OrdineNonModificabileException extends Exception {

    public OrdineNonModificabileException(String codiceOrdine, String statoOrdine){

         super("Ordine con codice" + codiceOrdine + 
               "e' nello stato:" + statoOrdine + "e non puo essere modificato"); 

    }
    
    public OrdineNonModificabileException(String messaggio) {
        super(messaggio);
    }
}
