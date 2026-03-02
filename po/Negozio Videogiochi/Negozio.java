import java.util.*;
import java.io.*;

public class Negozio {
    String nome;
    private List<Prodotto> prodotti = new ArrayList<>();
    private List<Vendita> materiali = new ArrayList<>();

    public Negozio(String nome) {
        this.nome = nome;
    }

    public void aggiungiProdotto(Prodotto p) {
        this.prodotti.add(p);
    }

    public Prodotto cercaProdotto(String titolo) {
        for (Prodotto p : prodotti) {
            if (p.getTitolo().equalsIgnoreCase(titolo)) {
                return p;
            }
        }
        return null;
    }

    public void creaVendita(Cliente c, Prodotto p, int quantita)
            throws ClienteNonValidoException, QuantitaNonDisponibileException {
        if (quantita > p.getQuantitaDisponibile()) {
            throw new QuantitaNonDisponibileException(p.getTitolo(), quantita, p.getQuantitaDisponibile());
        }
        c.validaNome(c.getNome());
        c.validaCognome(c.getCognome());
        c.validaEmail(c.getEmail());
        p.vendi(quantita);
        Vendita vendita = new Vendita(c, p, quantita, java.time.LocalDate.now());
        this.materiali.add(vendita);
    }

    public void caricaVenditeDaFile(String nomeFile) throws IOException, FileNotFoundException {
        File file = new File(nomeFile);

        if (!file.exists()) {
            throw new FileNotFoundException("File non trovato: " + nomeFile);
        }

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            br.readLine();

            while (br.readLine() != null) {

            }
        }

    }

    public void salvaVenditeSuFile(String nomeFile) throws IOException {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
            bw.write("Cliente,Prodotto,Quantita,PrezzoUnitario,PrezzoTotale,Data");
            bw.newLine();

            for (Vendita v : materiali) {
                String nomeCliente = v.getCliente().getNome() + " " + v.getCliente().getCognome();
                String rigaCsv = nomeCliente + "," + v.getProdotto().getTitolo() + "," +
                        v.getQuantita() + "," + v.getProdotto().getPrezzo() + "," +
                        v.getPrezzoTotale() + "," + v.getDataVendita().toString();
                bw.write(rigaCsv);
                bw.newLine();
            }
        }

    }

    public void visualizzaVendite() {
        if (this.materiali.isEmpty()) {
            System.out.println("Nessuna vendita registrata nel negozio.");
            return;
        }

        System.out.println("=== ELENCO VENDITE REGISTRATE ===");
        int contatore = 1;

        for (Vendita v : materiali) {
            System.out.println(
                    "Vendita " + contatore + " ->" +
                            " Data: " + v.getDataVendita() +
                            " | Cliente: " + v.getCliente().getNome() + " " + v.getCliente().getCognome() +
                            " | Prodotto: " + v.getProdotto().getTitolo() +
                            " | Q.tà: " + v.getQuantita() +
                            " | Totale: " + v.getPrezzoTotale() + "€");
            contatore++;
        }
    }

    public void visualizzaTuttiProdotti() {
        for (Prodotto p : prodotti) {
            System.out.println("Codice:" + p.getCodice() + "Titolo: " + p.getTitolo() +
                    "Prezzo: " + p.getPrezzo() + "$ Quantita: " + p.getQuantitaDisponibile());
        }

    }

}
