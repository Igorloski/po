import java.time.LocalDate;

public class Vendita {
    
    private Cliente cliente;
    private Prodotto prodotto;
    private int quantita;
    private double prezzoTotale;
    private LocalDate dataVendita;

    public Vendita(Cliente cliente, Prodotto prodotto, int quantita, LocalDate dataVendita) {
        this.cliente = cliente;
        this.prodotto = prodotto;
        this.quantita = quantita;
        this.prezzoTotale = prodotto.getPrezzo() * quantita;
        this.dataVendita = dataVendita;
    }

    public Cliente getCliente() {
        return cliente;
    } public Prodotto getProdotto() {
        return prodotto;
    } public int getQuantita() {
        return quantita;
    } public double getPrezzoTotale() {
        return prezzoTotale;
    } public LocalDate getDataVendita() {
        return dataVendita;
    }
    
    @Override
    public String toString() {
        return "Vendita: " + cliente.getNome() + " " + cliente.getCognome() + 
               " - " + prodotto.getTitolo() + " x" + quantita + 
               " - Totale: €" + String.format("%.2f", prezzoTotale) + 
               " [" + dataVendita + "]";
    }

    public String getDatiPerFile() {
        return cliente.getNome() + " " + cliente.getCognome() + "," +
               prodotto.getTitolo() + "," +
               quantita + "," +
               prodotto.getPrezzo() + "," +
               prezzoTotale + "," +
               dataVendita.toString();
    }
}