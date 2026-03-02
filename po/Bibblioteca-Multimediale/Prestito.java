import java.time.LocalDate;

public class Prestito extends Transazione {
    
    LocalDate dataInizio;
    LocalDate dataFine;
    double penalitaGiornaliera;

    public Prestito(LocalDate data, String utente, Materiale materiale,
                    LocalDate dataInizio, LocalDate dataFine, double penalitaGiornaliera){
                 
                super(dataFine, utente, materiale);
                this.dataInizio = dataInizio;
                this.dataFine = dataFine;
                this.penalitaGiornaliera = penalitaGiornaliera;
    }
    public LocalDate getDataInizio() {
        return dataInizio;
    }public LocalDate getDataFine() {
        return dataFine;
    }public double getPenalitaGiornaliera() {
        return penalitaGiornaliera;
    }
}
