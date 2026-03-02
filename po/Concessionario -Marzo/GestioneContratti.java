import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class GestioneContratti implements Gestionedati {
    private List<Contratto> contratti;

    public GestioneContratti(){
      this.contratti = new ArrayList<>();
    }
    public void aggiungiContratto(Contratto c) {
        this.contratti.add(c);
    }
    //Statistiche 
 // 1. Fatturato Totale (Somma di tutti i soldi guadagnati)
    public double calcolaFatturatoTotale() {
        double totale = 0.0;
        for (Contratto c : contratti) {

             if (c instanceof ContrattoVendita) {
                totale += ((ContrattoVendita) c).getPrezzoFinale();
            } else if (c instanceof ContrattoNoleggio) {
                totale += ((ContrattoNoleggio) c).getImportoTotale();
            }
        }
        return totale;
    }

    // 2. Numero Veicoli Venduti
    public int contaVeicoliVenduti() {
        int conta = 0;
        for (Contratto c : contratti) {
            // Se il contratto è di tipo VENDITA, incremento
            if (c instanceof ContrattoVendita) {
                conta++;
            }
        }
        return conta;
    }

    // 3. Numero Veicoli Noleggiati
    public int contaVeicoliNoleggiati() {
        int conta = 0;
        for (Contratto c : contratti) {
            // Se il contratto è di tipo NOLEGGIO, incremento
            if (c instanceof ContrattoNoleggio) {
                conta++;
            }
        }
        return conta;
    }

    // --- VISUALIZZAZIONE (Richiesta dalla traccia) ---

    public void visualizzaContratti() {
        System.out.println("--- CONTRATTI ATTIVI (Noleggi in corso) ---");
        for (Contratto c : contratti) {
            if (c instanceof ContrattoNoleggio) {
                // Controllo se è ancora attivo (Data Fine > Oggi)
                ContrattoNoleggio cn = (ContrattoNoleggio) c;
                if (cn.getDataFine().isAfter(LocalDate.now())) {
                    System.out.println(cn);
                }
            }
        }

        System.out.println("\n--- CONTRATTI CONCLUSI (Vendite e Noleggi finiti) ---");
        for (Contratto c : contratti) {
            if (c instanceof ContrattoVendita) {
                // Una vendita è sempre conclusa subito
                System.out.println(c);
            } else if (c instanceof ContrattoNoleggio) {
                // Controllo se è finito (Data Fine < Oggi)
                ContrattoNoleggio cn = (ContrattoNoleggio) c;
                if (cn.getDataFine().isBefore(LocalDate.now()) || cn.getDataFine().isEqual(LocalDate.now())) {
                    System.out.println(cn);
                }
            }
        }
    }

  @Override
  public void LeggiDati(String nomeFile){}

  @Override
  public void SalvaDati(String nomeFile){
 
    try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
        for (Contratto c : contratti) {
            
            if (c instanceof ContrattoNoleggio){
            ContrattoNoleggio cn = (ContrattoNoleggio) c; //CASTING ESPLICITO (DOWNCATING)
            bw.write("NOLEGGIO," + cn.getDatadiInizio() +","+ cn.getDataFine());
            bw.newLine();
            bw.write("Cliente: " + c.getCliente() +", CF:"+ c.getCF());
            bw.newLine();
            bw.write("Veicolo: " + c.getVeicoloconvolto());
            bw.newLine();
            LocalDate dataFine = cn.getDataFine();
            LocalDate dataInizio = cn.getDatadiInizio();
            long tempoNoleggio = ChronoUnit.DAYS.between(dataInizio, dataFine);
            double tariffa = cn.getImportoTotale() / tempoNoleggio;
            bw.write("Tariffa: " + tariffa + "$/giorno, Totale: " + cn.getImportoTotale() );
            bw.newLine();
            bw.write("Mod Pagamento: " );
            bw.newLine();
            } else if (c instanceof ContrattoVendita){
                ContrattoVendita cn = (ContrattoVendita) c; //CASTING ESPLICITO (DOWNCATING)
            bw.write("VENDITA," + c.getData());
            bw.newLine();
            bw.write("Cliente: " + c.getCliente() +", CF:"+ c.getCF());
            bw.newLine();
            bw.write("Veicolo: " + c.getVeicoloconvolto());
            bw.newLine();
            bw.write("Prezzo: " + cn.getPrezzoFinale() + " Sconto: " + cn.getSconto());
            bw.newLine();
            bw.write("Assicurazione: " );
            bw.newLine();
            } 
        }
    } catch (IOException e) {
        System.err.println("Errore scrittura file: " + e.getMessage());
    }  
 
  }
 
}
