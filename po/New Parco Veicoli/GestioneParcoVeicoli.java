import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class GestioneParcoVeicoli {
    private List<Veicolo> parcoVeicoli;

    public GestioneParcoVeicoli() {
        this.parcoVeicoli = new ArrayList<>();
    }

    public void aggiungiVeicolo(Veicolo v) {
        this.parcoVeicoli.add(v);
    }

    public void stampaVeicoli() {
        if (parcoVeicoli.isEmpty()) {
            System.out.println("Il parco veicoli è vuoto.");
            return;
        }
        for (Veicolo v : parcoVeicoli) {
            System.out.println(v.toString());
        }
    }

    public void caricaVeicoliDaFile(String nomeFile) {
        try (BufferedReader br = new BufferedReader(new FileReader(nomeFile))) {
            String riga;
            while ((riga = br.readLine()) != null) {
                if (riga.trim().isEmpty())
                    continue;
                String[] dati = riga.split(",");
                try {
                    String tipo = dati[0].trim().toUpperCase();
                    String targa = dati[1].trim();
                    String marca = dati[2].trim();
                    String modello = dati[3].trim();
                    int anno = Integer.parseInt(dati[4].trim());
                    double costo = Double.parseDouble(dati[5].trim());

                    if (tipo.equals("AUTO") || tipo.equals("AUTOMOBILE")) {
                        int posti = Integer.parseInt(dati[6].trim());
                        String tipoAuto = dati[7].trim();
                        Veicolo auto = new Automobile(targa, marca, modello, anno, costo, posti, tipoAuto);
                        aggiungiVeicolo(auto);
                    } else if (tipo.equals("FURGONE")) {
                        double capacita = Double.parseDouble(dati[6].trim());
                        Veicolo furgone = new Furgone(targa, marca, modello, anno, costo, capacita);
                        aggiungiVeicolo(furgone);
                    } else {
                        System.out.println("Formato sconosciuto. Tipo veicolo non riconosciuto: " + tipo);
                    }
                } catch (TargaInvalidaException e) {
                    System.out.println("Non caricato per Eccezione: " + e.getMessage() + " - riga: " + riga);
                } catch (Exception e) {
                    System.out.println("Errore nel parsing della riga: " + riga + " - Errore: " + e.getMessage());
                }
            }
            System.out.println("Operazione di caricamento dal file '" + nomeFile + "' terminata.");
        } catch (IOException e) {
            System.out.println("Errore I/O durante la lettura del file " + nomeFile + ": " + e.getMessage());
        }
    }

    public void salvaManutenzioniSuFile(String nomeFile) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
            for (Veicolo v : parcoVeicoli) {
                if (v.necessitaManutenzione()) {
                    bw.write(v.getTarga());
                    bw.newLine();
                }
            }
            System.out.println("Targhe salvate correttamente nel file: " + nomeFile);
        } catch (IOException e) {
            System.out.println("Errore I/O durante la scrittura del file " + nomeFile + ": " + e.getMessage());
        }
    }

    public List<Veicolo> getParcoVeicoli() {
        return parcoVeicoli;
    }
}
