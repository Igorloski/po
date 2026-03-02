public interface Prenotabile {
    void prenota(Cliente c) throws CameraOccupatException, ClienteNonValidoException;
    void libera();
    boolean isPrenotata();
}
