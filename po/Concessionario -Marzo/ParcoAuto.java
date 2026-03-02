import java.util.*;
import java.io.*;

public class ParcoAuto implements Gestionedati {

    private List<Veicolo> veicoli;

    public ParcoAuto(){
      this.veicoli = new ArrayList<>();
    }
    public void aggiungiVeicolo(Veicolo v) {
        this.veicoli.add(v);
    }

@Override
public void LeggiDati(String nomeFile){

    try(BufferedReader br = new BufferedReader(new FileReader(nomeFile))){
       String linea;

         while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty()) continue;
              String[] dati = linea.split(",", -1);

            String tipo = dati[0].trim();
            String targa = dati[1].trim();
            String marca = dati[2].trim();
            String modello  = dati[3].trim();
            int anno = Integer.parseInt(dati[4].trim());
            double prezzo = Double.parseDouble(dati[5].trim());

         if ( tipo.equals("VeicoloNoleggio")){
            double tariffagiornaliera = Double.parseDouble(dati[6].trim());
            double cauzione = Double.parseDouble(dati[7].trim());
            boolean assicurazione = Boolean.parseBoolean(dati[8].trim());  
            
            VeicoloNoleggio n = new VeicoloNoleggio(targa, marca, modello, anno, prezzo, tariffagiornaliera, cauzione, assicurazione);
            this.veicoli.add(n);

          } else if (tipo.equals("VeicoloVendita")){
            int garanziaanni = Integer.parseInt(dati[6].trim());
            boolean finanziabile = Boolean.parseBoolean(dati[7].trim());
            boolean nuovo = Boolean.parseBoolean(dati[8].trim());

            VeicoloVendita v = new VeicoloVendita(targa, marca, modello, anno, prezzo, garanziaanni, finanziabile, nuovo);
            this.veicoli.add(v);
            }
         }
    } catch(IOException e) {
        System.err.println(e.getMessage());
    } catch (NumberFormatException e) {
        System.err.println("Errore nel formato dei numeri nel CSV: " + e.getMessage());
    } catch (ArrayIndexOutOfBoundsException e) {
        System.err.println("Errore: la riga del CSV non ha abbastanza campi.");
    }
}

@Override
public void SalvaDati(String nomeFile){}
 

}
