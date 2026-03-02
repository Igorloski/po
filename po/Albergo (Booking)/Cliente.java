import java.time.LocalDate;
import java.util.Objects;

public class Cliente {
    private String nome;
    private String cognome;
    private String email;
    private String telefono;
    private LocalDate dataRegistrazione;

    public Cliente(String nome, String cognome, String email, String telefono) throws ClienteNonValidoException {
        setNome(nome);
        setCognome(cognome);
        setEmail(email);
        this.telefono = telefono;
        this.dataRegistrazione = LocalDate.now();
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws ClienteNonValidoException {
        if (nome == null || nome.trim().isEmpty() || nome.trim().length() < 2) {
            throw new ClienteNonValidoException("Errore nel campo NOME: deve contenere almeno 2 caratteri", "NOME");
        }
        this.nome = nome.trim();
    }

    public String getCognome() {
        return cognome;
    }

    public void setCognome(String cognome) throws ClienteNonValidoException {
        if (cognome == null || cognome.trim().isEmpty() || cognome.trim().length() < 2) {
            throw new ClienteNonValidoException("Errore nel campo COGNOME: deve contenere almeno 2 caratteri",
                    "COGNOME");
        }
        this.cognome = cognome.trim();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws ClienteNonValidoException {
        if (email == null || email.trim().isEmpty() || !email.contains("@") || !email.contains(".")) {
            throw new ClienteNonValidoException("Errore nel campo EMAIL: formato email non valido", "EMAIL");
        }
        this.email = email.trim();
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public LocalDate getDataRegistrazione() {
        return dataRegistrazione;
    }

    @Override
    public String toString() {
        return String.format("[Cliente] %s %s - Email: %s - Tel: %s", nome, cognome, email, telefono);
    }

    public String getInformazioniPerFile() {
        return String.format("%s,%s,%s,%s,%s", nome, cognome, email, telefono, dataRegistrazione.toString());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Cliente cliente = (Cliente) o;
        return Objects.equals(email, cliente.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }
}
