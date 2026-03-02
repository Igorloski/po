
public class OrdineCibo extends Ordine implements Tracciabile { // Apre la classe

    // Attributi specifici
    private String nomeRistorante;
    private int numeroPiatti;
    private boolean richiedePosateMonouso;

    // --- COSTRUTTORE ---
    // Deve prendere I dati del padre + I dati del figlio
    public OrdineCibo(String codiceOrdine, String indirizzoConsegna, int tempoPreparazioneMinuti, 
        double importoTotale, String nomeRistorante, int numeroPiatti, boolean richiedePosateMonouso) { 
   
        // 1. Prima cosa: passo i dati al padre
        super(codiceOrdine, indirizzoConsegna, tempoPreparazioneMinuti, importoTotale); 
        
        // 2. Poi salvo i miei dati
        this.nomeRistorante = nomeRistorante;
        this.numeroPiatti = numeroPiatti;
        this.richiedePosateMonouso = richiedePosateMonouso;
    }

    // --- IMPLEMENTAZIONE METODI ASTRATTI ---

    @Override // Buona norma scriverlo
    public String getDettaglioOrdine() {
        return "Ordine Cibo da " + this.nomeRistorante + 
               ": " + this.numeroPiatti + " piatti, " +
               "Importo: €" + this.importoTotale + ", " + // importoTotale viene da Ordine
               "Indirizzo: " + this.indirizzoConsegna + ", " +
               "Codice: " + this.codiceOrdine;
    }

    @Override
    public double calcolaCostoConsegna(double distanzaKm) {
        double costoConsegna = 0.0;

        // Regola 1: Costo base e distanza
        if (distanzaKm <= 2.0) {
            costoConsegna = 2.50;
        } else {
            double kmExtra = distanzaKm - 2.0;
            costoConsegna = 2.50 + (kmExtra * 0.50);
        }

        // Regola 2: Posate (si aggiunge al totale calcolato prima)
        if (this.richiedePosateMonouso) {
            costoConsegna += 0.30; // += significa aggiungi a quello che c'era
        }

        return costoConsegna; // Restituisco IL COSTO, non l'importo totale!
    }
    // --- IMPLEMENTAZIONE INTERFACCIA TRACCIABILE ---

    @Override
    public boolean corrispondeIndirizzo(String viaOQuartiere) {
        // La traccia chiede "case-insensitive" (ignora maiuscole/minuscole)
        // Quindi trasformiamo tutto in minuscolo prima di controllare.
        
        String indirizzoMinuscolo = this.indirizzoConsegna.toLowerCase();
        String ricercaMinuscola = viaOQuartiere.toLowerCase();
        
        // .contains() controlla se la parola è dentro la frase
        return indirizzoMinuscolo.contains(ricercaMinuscola);
    }

    @Override
    public boolean corrispondeStato(String statoDaCercare) {
        return this.statoOrdine.equals(statoDaCercare);
    }
    // METODI GETTER E SETTER
public String getNomeRistorante() {
    return nomeRistorante;
}

public int getNumeroPiatti() {
    return numeroPiatti;
}

// Per i booleani si usa "is" invece di "get"
public boolean isRichiedePosateMonouso() {
    return richiedePosateMonouso;
}

} 
   