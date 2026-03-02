import java.util.*;
import java.io.*;
import java.time.*;

public class GestioneTransazioni implements GestioneDati {
    
    private List<Transazione> transazioni;

    public GestioneTransazioni(){
      this.transazioni = new ArrayList<>();
    } public void aggiungiVendita(Vendita v) {
        this.transazioni.add(v);
    } public void aggiungiPrestito(Prestito p) throws MaterialeNonDisponibileException {
        for (Transazione t : transazioni) {
        if (t instanceof Prestito) {
            Prestito prestitoAttivo = (Prestito) t;
             if (prestitoAttivo.getMateriale().getCodice().equals(p.getMateriale().getCodice()) && 
               (prestitoAttivo.getDataFine().isAfter(LocalDate.now()) || prestitoAttivo.getDataFine().isEqual(LocalDate.now()))) {
                
    throw new MaterialeNonDisponibileException("Errore: Il materiale " + p.getMateriale().getTitolo() + " è già in prestito!");
            }
        }
    }
        this.transazioni.add(p);
    }
    //Statistiche 
  public int PrestitiAttivi(){
  int conta = 0;
    for (Transazione o : transazioni){
        if ( o instanceof Prestito) { //Casting 
            Prestito p = (Prestito) o;
           if (p.getDataFine().isAfter((LocalDate.now()))) {
              conta++;
           }  
        }        
    }
        return conta;
} public int PrestitiConclusi(){
  int conta = 0;
    for (Transazione o : transazioni){
        if ( o instanceof Prestito) {
            Prestito p = (Prestito) o;
            if (p.getDataFine().isBefore(LocalDate.now()) || p.getDataFine().isEqual(LocalDate.now())) {
              conta++;
           }  
        }        
    }
        return conta;
} public int MaterialiVenduti(){
  int conta = 0;
    for (Transazione o : transazioni){
        if ( o instanceof Vendita) {
              conta++;
           }          
    }
        return conta;
} public Double IncassoVendite(){
  Double conta = 0.0;
    for (Transazione o : transazioni){
        if ( o instanceof Vendita) {
             Vendita v = (Vendita) o;
              conta += v.getPrezzoFinale();
           }          
    }
        return conta;
} public String Materialepiurichiesto() {
    String Cartaceo = "MaterialeCartaceo";
    String Digitale = "MaterialeDigitale";
    int cartaceo = 0;
    int digitale = 0;
    
    for (Transazione o : transazioni) {
        if (o.getMateriale() instanceof MaterialeCartaceo) {
            cartaceo++;
        } 
        if (o.getMateriale() instanceof MaterialeDigitale) {
            digitale++;
        }
    } 
    
    if (cartaceo > digitale) {
        return Cartaceo;
    } else if (digitale > cartaceo) {
        return Digitale;
    } else {
        return "Parità: entrambi richiesti allo stesso modo"; 
    }
}
   @Override
public void carica(String nomeFile){}

@Override
public void salva(String nomeFile){
try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
    for( Transazione o : transazioni){
      
        if ( o instanceof Vendita) {
            Vendita v = (Vendita) o;
          bw.write("VENDITA," + o.getData());
            bw.newLine();
            bw.write("Utente: " + o.getUtente());
            bw.newLine();
            bw.write("Materiale: " + o.getMateriale());
            bw.newLine();
            bw.write("Prezzo: " + v.getPrezzoFinale() + "$ (Sconto: " +  v.getSconto() + "$)" );
            bw.newLine();
            bw.write("Mod Pagamento: " + v.getMetodoPagamento() );
            bw.newLine();
        } else if ( o instanceof Prestito){
        Prestito p = (Prestito) o;
            bw.write("PRESTITO," + p.getDataInizio() +","+ p.getDataFine());
            bw.newLine();
            bw.write("Utente: " + o.getUtente());
            bw.newLine();
            bw.write("Materiale: " + o.getMateriale());
            bw.newLine();
            bw.write("Penalita: " + p.getPenalitaGiornaliera() + "$");
            bw.newLine();
        }
      }

    } catch (IOException e){
       System.err.println("Errore scrittura file: " + e.getMessage());
    }

  } 

  
}
