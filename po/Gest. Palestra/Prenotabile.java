public interface Prenotabile {
    void prenotaPosto(String nomeCliente) throws PostiEsauritiException, ClienteGiaIscrittoException;

    void annullaPrenotazione(String nomeCliente);

    int getPostiDisponibili();
}