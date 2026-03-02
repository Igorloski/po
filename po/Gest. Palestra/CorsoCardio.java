public class CorsoCardio extends Corso implements Prenotabile, Statistiche {
    private int livelloIntensita; // 1-5
    private String attrezzaturaRichiesta;

    public CorsoCardio(String nome, String istruttore, int durataMinuti, int maxPartecipanti, double costo,
            int livelloIntensita, String attrezzaturaRichiesta) {
        super(nome, istruttore, durataMinuti, maxPartecipanti, costo);
        this.livelloIntensita = livelloIntensita;
        this.attrezzaturaRichiesta = attrezzaturaRichiesta;
    }

    @Override
    public double calcolaCostoTotale() {
        return getCosto() + (livelloIntensita * 5);
    }

    @Override
    public String getDescrizione() {
        return "Intensita: " + livelloIntensita + " Attrezzatura: " + attrezzaturaRichiesta;
    }

    public int getLivelloIntensita() {
        return livelloIntensita;
    }

    public String getAttrezzaturaRichiesta() {
        return attrezzaturaRichiesta;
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

    @Override
    public int getNumeroPartecipanti() {
        return iscritti.size();
    }

    @Override
    public double calcolaIncassoTotale() {
        return getNumeroPartecipanti() * calcolaCostoTotale();
    }

    @Override
    public double getPercentualeOccupazione() {
        if (maxPartecipanti == 0)
            return 0;
        return (double) iscritti.size() / maxPartecipanti * 100.0;
    }
}
