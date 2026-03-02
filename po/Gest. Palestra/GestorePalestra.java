import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Locale;

public class GestorePalestra {
    private List<Corso> corsi;
    private Map<String, List<String>> iscrittiPerCorso;

    public GestorePalestra() {
        this.corsi = new ArrayList<>();
        this.iscrittiPerCorso = new HashMap<>();
    }

    public void caricaCorsi(String nomeFile) throws FileFormatoException {
        try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty())
                    continue;
                String[] dati = line.split(",");
                if (dati.length < 8) {
                    throw new FileFormatoException("Formato riga non valido: " + line);
                }
                String nome = dati[0];
                String tipo = dati[1];
                String istruttore = dati[2];
                int durata = Integer.parseInt(dati[3]);
                int maxPartecipanti = Integer.parseInt(dati[4]);
                double costo = Double.parseDouble(dati[5]);

                Corso corso;
                switch (tipo.toUpperCase()) {
                    case "CARDIO":
                        int intensita = Integer.parseInt(dati[6]);
                        String attrezzatura = dati[7];
                        corso = new CorsoCardio(nome, istruttore, durata, maxPartecipanti, costo, intensita,
                                attrezzatura);
                        break;
                    case "FORZA":
                        int peso = Integer.parseInt(dati[6]);
                        int esercizi = Integer.parseInt(dati[7]);
                        corso = new CorsoForza(nome, istruttore, durata, maxPartecipanti, costo, peso, esercizi);
                        break;
                    case "YOGA":
                        String tipoYogaParam = dati[6];
                        String difficolta = dati[7];
                        corso = new CorsoYoga(nome, istruttore, durata, maxPartecipanti, costo, tipoYogaParam,
                                difficolta);
                        break;
                    default:
                        throw new FileFormatoException("Tipo di corso sconosciuto: " + tipo);
                }
                corsi.add(corso);
                iscrittiPerCorso.put(nome, new ArrayList<>());
            }
        } catch (IOException | NumberFormatException e) {
            throw new FileFormatoException("Errore durante la lettura del file: " + e.getMessage());
        }
    }

    public void prenotaCliente(String nomeCorso, String nomeCliente)
            throws CorsoNonTrovatoException, PostiEsauritiException {
        Corso corso = trovaCorso(nomeCorso);

        if (corso instanceof Prenotabile) {
            try {
                ((Prenotabile) corso).prenotaPosto(nomeCliente);
                iscrittiPerCorso.get(nomeCorso).add(nomeCliente);
            } catch (ClienteGiaIscrittoException e) {
                System.err.println("Attenzione: " + e.getMessage());
            }
        } else {
            System.err.println("Il corso " + nomeCorso + " non permette prenotazioni.");
        }
    }

    public Corso trovaCorso(String nome) throws CorsoNonTrovatoException {
        for (Corso c : corsi) {
            if (c.getNome().equalsIgnoreCase(nome)) {
                return c;
            }
        }
        throw new CorsoNonTrovatoException("Corso " + nome + " non trovato.");
    }

    public void generaReport(String nomeFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
            bw.write("corso,istruttore,partecipanti,incasso,occupazione_percentuale\n");
            for (Corso c : corsi) {
                if (c instanceof Statistiche) {
                    Statistiche stat = (Statistiche) c;
                    String riga = String.format(Locale.US, "%s,%s,%d,%.1f,%.1f\n",
                            c.getNome(), c.getIstruttore(), stat.getNumeroPartecipanti(),
                            stat.calcolaIncassoTotale(), stat.getPercentualeOccupazione());
                    bw.write(riga);
                } else if (c instanceof CorsoYoga) {
                    // Se yoga non ha statistiche ma ha iscritti
                    double incasso = c.calcolaCostoTotale() * c.getIscritti().size();
                    double occupazione = c.getMaxPartecipanti() == 0 ? 0
                            : (double) c.getIscritti().size() / c.getMaxPartecipanti() * 100.0;
                    String riga = String.format(Locale.US, "%s,%s,%d,%.1f,%.1f\n",
                            c.getNome(), c.getIstruttore(), c.getIscritti().size(),
                            incasso, occupazione);
                    bw.write(riga);
                }
            }
        } catch (IOException e) {
            System.err.println("Errore durante la generazione del report: " + e.getMessage());
        }
    }

    public void mostraCorsiDisponibili() {
        System.out.println("=== CORSI DISPONIBILI ===");
        for (Corso c : corsi) {
            String tipo = "";
            if (c instanceof CorsoCardio)
                tipo = "Cardio";
            else if (c instanceof CorsoForza)
                tipo = "Forza";
            else if (c instanceof CorsoYoga)
                tipo = "Yoga";

            int posti = c.getMaxPartecipanti();
            if (c instanceof Prenotabile) {
                posti = ((Prenotabile) c).getPostiDisponibili();
            }

            System.out.printf(Locale.US, "%s (%s) - Istruttore: %s\nDurata: %d min, Costo: %.1f€, Posti: %d/%d\n\n",
                    c.getNome(), tipo, c.getIstruttore(), c.getDurataMinuti(), c.getCosto(), posti,
                    c.getMaxPartecipanti());
        }
    }

    public List<String> getClientiCorso(String nomeCorso) {
        return iscrittiPerCorso.getOrDefault(nomeCorso, new ArrayList<>());
    }
}
