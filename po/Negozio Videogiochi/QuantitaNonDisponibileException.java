public class QuantitaNonDisponibileException extends Exception {

    public QuantitaNonDisponibileException(String Titolo,int quantita, int quantitaDisponibile){
        super( "Quantità non disponibile per "+ Titolo +" (Richiesti:"+ quantita +",Disponibili:"+ quantitaDisponibile + ")");
    }
    
}
