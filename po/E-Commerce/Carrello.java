import java.util.ArrayList;
import java.util.List;

public class Carrello {
    private List<Prodotto> prodotti;

    public Carrello() {
        this.prodotti = new ArrayList<>();
    }

    public void aggiungiProdotto(Prodotto prodotto) {
        prodotti.add(prodotto);
        System.out.println("Prodotto aggiunto: " + prodotto.getDescrizione());
    }

    public void rimuoviProdotto(Prodotto prodotto) {
        if (prodotti.remove(prodotto)) {
            System.out.println("Prodotto rimosso: " + prodotto.getDescrizione());
        } else {
            System.out.println("Prodotto non trovato nel carrello.");
        }
    }

    public double calcolaTotale() {
        double totale = 0;
        for (Prodotto p : prodotti) {
            double prezzoProdotto = p.getPrezzo();
            // Bonus: Sistema di sconti
            if (p instanceof Libro) {
                prezzoProdotto *= 0.90; // Sconto 10%
            } else if (p instanceof ProdottoElettronico) {
                prezzoProdotto *= 0.95; // Sconto 5%
            }
            totale += prezzoProdotto;
        }
        return totale;
    }

    public void stampaRiepilogo() {
        System.out.println("\n--- RIEPILOGO ORDINE ---");
        String indirizzoSpedizione = null;

        if (prodotti.isEmpty()) {
            System.out.println("Il carrello è vuoto.");
            return;
        }

        System.out.println("Elenco Prodotti:");
        for (Prodotto p : prodotti) {
            System.out.println("- " + p.toString());

            // Assume the first valid address is the shipping address for the whole order
            if (indirizzoSpedizione == null && p instanceof ISpedibile) {
                indirizzoSpedizione = ((ISpedibile) p).getIndirizzoDiSpedizione();
            }
        }

        System.out.println("------------------------");
        System.out.printf("Totale dell'ordine (con sconti applicati): €%.2f\n", calcolaTotale());

        if (indirizzoSpedizione != null) {
            System.out.println("Indirizzo di spedizione: " + indirizzoSpedizione);
        } else {
            System.out.println("Nessun indirizzo di spedizione disponibile per i prodotti attuali.");
        }
        System.out.println("------------------------\n");
    }
}
