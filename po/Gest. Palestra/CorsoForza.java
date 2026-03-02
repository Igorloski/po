public class CorsoForza extends Corso implements Prenotabile, Statistiche {
    private int pesoMassimo;
    private int numeroEsercizi;

    public CorsoForza(String nome, String istruttore, int durataMinuti, int maxPartecipanti, double costo,
            int pesoMassimo, int numeroEsercizi) {
        super(nome, istruttore, durataMinuti, maxPartecipanti, costo);
        this.pesoMassimo = pesoMassimo;
        this.numeroEsercizi = numeroEsercizi;
    }

    @Override
    public double calcolaCostoTotale() {
        return getCosto() + (numeroEsercizi * 2);
    }

    @Override
    public String getDescrizione() {
        return "Peso Massimo: " + pesoMassimo + " Numero Esercizi: " + numeroEsercizi;
    }

    public int getPesoMassimo() {
        return pesoMassimo;
    }

    public int getNumeroEsercizi() {
        return numeroEsercizi;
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
