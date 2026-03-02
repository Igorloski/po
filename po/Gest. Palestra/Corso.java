import java.util.ArrayList;
import java.util.List;

public abstract class Corso {
    protected String nome;
    protected String istruttore;
    protected int durataMinuti;
    protected int maxPartecipanti;
    protected double costo;
    protected List<String> iscritti;

    public Corso(String nome, String istruttore, int durataMinuti, int maxPartecipanti, double costo) {
        this.nome = nome;
        this.istruttore = istruttore;
        this.durataMinuti = durataMinuti;
        this.maxPartecipanti = maxPartecipanti;
        this.costo = costo;
        this.iscritti = new ArrayList<>();
    }

    public abstract String getDescrizione();

    public abstract double calcolaCostoTotale();

    public String getNome() {
        return nome;
    }

    public String getIstruttore() {
        return istruttore;
    }

    public int getDurataMinuti() {
        return durataMinuti;
    }

    public double getCosto() {
        return costo;
    }

    public int getMaxPartecipanti() {
        return maxPartecipanti;
    }

    public List<String> getIscritti() {
        return iscritti;
    }
}
