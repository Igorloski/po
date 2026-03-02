public abstract class Camera implements Prenotabile, Pagabile {
    protected int numero;
    protected double prezzo;
    protected boolean disponibile;
    protected int maxOspiti;

    public Camera(int numero, double prezzo, int maxOspiti) {
        this.numero = numero;
        this.prezzo = prezzo;
        this.disponibile = true;
        this.maxOspiti = maxOspiti;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getPrezzo() {
        return prezzo;
    }

    public void setPrezzo(double prezzo) {
        this.prezzo = prezzo;
    }

    public boolean isDisponibile() {
        return disponibile;
    }

    public void setDisponibile(boolean disponibile) {
        this.disponibile = disponibile;
    }

    public int getMaxOspiti() {
        return maxOspiti;
    }

    public void setMaxOspiti(int maxOspiti) {
        this.maxOspiti = maxOspiti;
    }

    @Override
    public void prenota(Cliente c) throws CameraOccupatException, ClienteNonValidoException {
        if (!disponibile) {
            throw new CameraOccupatException("La camera numero " + numero + " è già occupata per le date richieste");
        }
        if (c == null) {
            throw new ClienteNonValidoException("Errore: cliente nullo", "CLIENTE");
        }
        this.disponibile = false;
    }

    @Override
    public void libera() {
        this.disponibile = true;
    }

    @Override
    public boolean isPrenotata() {
        return !this.disponibile;
    }

    public abstract void visualizzaDettagli();
}
