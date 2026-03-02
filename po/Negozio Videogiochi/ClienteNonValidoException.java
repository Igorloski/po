public class ClienteNonValidoException extends Exception {
    
    private String campo;

    //  IL COSTRUTTORE CHE SALVA TE E IL MAIN (
    public ClienteNonValidoException(String messaggio) {
        super(messaggio);
        this.campo = "Sconosciuto"; // Valore di default
    }

    public ClienteNonValidoException(String messaggio, String campo) {
        super(messaggio);
        this.campo = campo;
    }

    public String getCampo() {
        return campo;
    }
}