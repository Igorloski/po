public class ContrattoVendita extends Contratto {
    double sconto;
    String ModPagamento;
    double prezzoFinale;
    
    public ContrattoVendita(String data, String cliente, String Veicoloconvolto, String CF, double sconto, String ModPagamento, double prezzoFinale) {
        this.data = data;
        this.cliente = cliente;
        this.Veicoloconvolto = Veicoloconvolto;
        this.CF = CF;
        this.sconto = sconto;
        this.ModPagamento = ModPagamento;
        this.prezzoFinale = prezzoFinale;
    }


    public String getModPagamento() {
        return ModPagamento;
    }public double getPrezzoFinale() {
        return prezzoFinale;
    }public double getSconto() {
        return sconto;
    }
}
