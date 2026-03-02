/* classe astratta  */

// 1. Definiamo la classe astratta
public abstract class Ordine {

    // 1.1 Attributi PROTECTED (visibili alle classi figlie)
    protected String codiceOrdine;
    protected String indirizzoConsegna;
    protected double importoTotale;
    protected String statoOrdine;
    protected int tempoPreparazioneMinuti;

    // 1.2 Costruttore
    // NOTA: Non passo 'statoOrdine' tra i parametri perché lo imposto fisso io.
    public Ordine(String codiceOrdine, String indirizzoConsegna, int tempoPreparazioneMinuti, double importoTotale) {
        this.codiceOrdine = codiceOrdine;          
        this.indirizzoConsegna = indirizzoConsegna; 
        this.tempoPreparazioneMinuti = tempoPreparazioneMinuti;
        this.importoTotale = importoTotale;
        
        // Questo lo fisso io, non me lo faccio passare dall'esterno!
        this.statoOrdine = "IN_PREPARAZIONE"; 
    }

    // Metodi Getter e Setter 
    public String getStatoOrdine() {
        return statoOrdine;
    }
    public String getcodiceOrdine() {
        return codiceOrdine;
    }
    public String getindirizzoConsegna() {
        return indirizzoConsegna;
    }
    public double getimportoTotale() { 
        return importoTotale;
    }
    public int gettempoPreparazioneMinuti() {
        return tempoPreparazioneMinuti;
    }
    
    // --- METODI ASTRATTI (Il "Contratto") ---
    // Non hanno corpo {}, finiscono con ;
    // Le classi figlie (Cibo, Spesa) saranno OBBLIGATE a scrivere il codice qui dentro.
    public abstract String getDettaglioOrdine(); 

    public abstract double calcolaCostoConsegna(double distanzaKm);

    // --- METODI CONCRETI (Quelli comuni a tutti) ---
    // Questi sono uguali per Cibo, Spesa e Farmaci, quindi li scriviamo qui una volta sola.
    
    public void avviaConsegna() {
        this.statoOrdine = "IN_CONSEGNA";
    }

    public void completaConsegna() {
        this.statoOrdine = "CONSEGNATO";
    }

    public void annullaOrdine() {
        this.statoOrdine = "ANNULLATO";
    }
    public void setStatoOrdine(String nuovoStato) {
    this.statoOrdine = nuovoStato;
    }
    public void setImportoTotale(double nuovoImporto) {
    this.importoTotale = nuovoImporto;
    }

    
}