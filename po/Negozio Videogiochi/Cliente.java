import java.util.Objects;

public class Cliente {
    String nome;
    String cognome;
    String email;
    String tessera;

    public Cliente(String nome, String cognome, String email, String tessera) throws ClienteNonValidoException {
        validaNome(nome);
        validaCognome(cognome);
        validaEmail(email);
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.tessera = tessera;
    }

    public void validaNome(String nome) throws ClienteNonValidoException {
        if (nome == null || nome.trim().isEmpty() || nome.trim().length() < 2) {
            throw new ClienteNonValidoException("deve contenere almeno 2 caratteri e non essere vuoto", "NOME");
        }
    }

    public void validaCognome(String cognome) throws ClienteNonValidoException {
        if (cognome == null || cognome.trim().isEmpty() || cognome.trim().length() < 2) {
            throw new ClienteNonValidoException("deve contenere almeno 2 caratteri e non essere vuoto", "COGNOME");
        }
    }

    public void validaEmail(String email) throws ClienteNonValidoException {
        if (email == null || email.trim().isEmpty() || !email.contains("@") || !email.contains(".")) {
            throw new ClienteNonValidoException("deve contenere la @ e il punto e non essere vuoto", "EMAIL");
        }
    }

    @Override
    public String toString() {
        String stringa = "[CLIENTE]" + nome + cognome + " - Email:" + email;
        return stringa;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }
        Cliente altroCliente = (Cliente) obj;

        return this.email.equals(altroCliente.email);
    }

    @Override
    public int hashCode() {
        return Objects.hash(email);
    }

    public String getCognome() {
        return cognome;
    }

    public String getEmail() {
        return email;
    }

    public String getNome() {
        return nome;
    }

    public String getTessera() {
        return tessera;
    }

}
