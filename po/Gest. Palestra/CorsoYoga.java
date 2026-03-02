public class CorsoYoga extends Corso implements Prenotabile {
    private String tipoYoga;
    private String livelloDifficolta;

    public CorsoYoga(String nome, String istruttore, int durataMinuti, int maxPartecipanti, double costo,
            String tipoYoga, String livelloDifficolta) {
        super(nome, istruttore, durataMinuti, maxPartecipanti, costo);
        this.tipoYoga = tipoYoga;
        this.livelloDifficolta = livelloDifficolta;
    }

    @Override
    public double calcolaCostoTotale() {
        return getCosto();
    }

    @Override
    public String getDescrizione() {
        return "Tipo Yoga: " + tipoYoga + " Livello Difficolta: " + livelloDifficolta;
    }

    public String getTipoYoga() {
        return tipoYoga;
    }

    public String getLivelloDifficolta() {
        return livelloDifficolta;
    }

    @Override
    public void prenotaPosto(String nomeCliente) throws PostiEsauritiException, ClienteGiaIscrittoException {
        if (iscritti.contains(nomeCliente)) {
            throw new ClienteGiaIscrittoException("Cliente " + nomeCliente + " gia iscritto a questo corso.");
        }
        if (getPostiDisponibili() <= 0) {
            throw new PostiEsauritiException("Posti esauriti per il corso " + nome);
        }
        iscritti.add(nomeCliente);
    }

    @Override
    public void annullaPrenotazione(String nomeCliente) {
        iscritti.remove(nomeCliente);
    }

    @Override
    public int getPostiDisponibili() {
        return maxPartecipanti - iscritti.size();
    }
}
