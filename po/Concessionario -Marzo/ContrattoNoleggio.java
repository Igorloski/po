import java.time.LocalDate;

public class ContrattoNoleggio extends Contratto{
    LocalDate DatadiInizio;
    LocalDate DataFine;
    double ImportoTotale;
    
    
    public ContrattoNoleggio(String data, String cliente, String Veicoloconvolto,String CF,
    LocalDate DatadiInizio, LocalDate DataFine, double ImportoTotale) {
        this.data = data;
        this.cliente = cliente;
        this.Veicoloconvolto = Veicoloconvolto;
        this.CF = CF;
        this.DatadiInizio = DatadiInizio;
        this.DataFine = DataFine;
        this.ImportoTotale = ImportoTotale;
    }

    public LocalDate getDataFine() {
        return DataFine;
    }public LocalDate getDatadiInizio() {
        return DatadiInizio;
    }public double getImportoTotale() {
        return ImportoTotale;
  
}


}