import java.io.*;
import java.util.*;

public class Catalogo implements GestioneDati {
    private List<Materiale> materiali;

    public Catalogo(){
      this.materiali = new ArrayList<>();
    } public void aggiungirisorse(Materiale m) {
        this.materiali.add(m);
    } public void rimuovirisorse(Materiale m) {
        this.materiali.remove(m);
    } public void stampaCatalogo() { 
        for ( Materiale o: materiali){
            if ( o instanceof MaterialeCartaceo){
                System.out.println("Materiale Cartaceo");
            } else if (o instanceof MaterialeDigitale){
                System.out.println("Materiale Digitale");
            } if (o.isInPrestito()){
                 System.out.println("In Prestito!");
            } else if (!o.isInPrestito()){
                 System.out.println("Prestabile/Vendibile");
        }
   
    }
}
@Override
public void carica(String nomeFile){

    try(BufferedReader br = new BufferedReader(new FileReader(nomeFile))){
       String linea;

         while ((linea = br.readLine()) != null) {
            if (linea.trim().isEmpty()) continue;
              String[] dati = linea.split(",", -1);

            String tipo = dati[0].trim();
            String codice = dati[1].trim();
            String titolo = dati[2].trim();
            int anno = Integer.parseInt(dati[3].trim());
            String genere = dati[4].trim();
            double prezzo = Double.parseDouble(dati[5].trim());

         if ( tipo.equals("MaterialeCartaceo")){
            String autore = dati[6].trim();
            int numeroPagine = Integer.parseInt(dati[7].trim());
            String ISBN  = dati[8].trim();  
            
            MaterialeCartaceo n = new MaterialeCartaceo(codice, titolo, anno, genere, prezzo, autore, numeroPagine, ISBN);
            this.materiali.add(n);

          } else if (tipo.equals("MaterialeDigitale")){
            String formato = dati[6].trim();
            double dimensioniMB = Double.parseDouble(dati[7].trim());
            boolean drm = Boolean.parseBoolean(dati[8].trim());

            MaterialeDigitale v = new MaterialeDigitale(codice, titolo, anno, genere, prezzo, formato, dimensioniMB, drm);
            this.materiali.add(v);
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
public void salva(String nomeFile){
try (BufferedWriter bw = new BufferedWriter(new FileWriter(nomeFile))) {
    for( Materiale o : materiali){
      
        if ( o instanceof MaterialeCartaceo) {
            MaterialeCartaceo mc = (MaterialeCartaceo) o;
          bw.write("MaterialeCartaceo" + "," + mc.getCodice()+","+ mc.getTitolo()+ "," + mc.getAnnoPubblicazione() + "," + mc.getGenere() +
        "," + mc.getPrezzo() + "," + mc.getAutore() + "," + mc.getNumeroPagine() + "," + mc.getISBN());

        } else if ( o instanceof MaterialeDigitale){
        MaterialeDigitale md = (MaterialeDigitale) o;
        bw.write("MaterialeDigitale" + "," + md.getCodice()+","+ md.getTitolo()+ "," + md.getAnnoPubblicazione() + "," + md.getGenere() +
       "," + md.getFormato() + "," + md.getDimensioniMB() + "," + md.getdrm());
        }
      }

    } catch (IOException e){
       System.err.println("Errore scrittura file: " + e.getMessage());
    }

  }
}