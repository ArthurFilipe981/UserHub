public class Usuario {
    private String nick;
    private String email;
    private String senha;

    public Usuario(String nick, String email, String senha) {
        setNick(nick);
        setEmail(email);
        setSenha(senha);
    }

    public String getNick() { return nick; }
    public String getEmail() { return email; }
    public String getSenha() { return senha; }

    public void setNick(String nick) throws IllegalArgumentException {
        if (nick.equals("")) throw new IllegalArgumentException("Erro: nome invalido");
        this.nick = nick;
    }

    public void setEmail(String email) throws IllegalArgumentException {
        if (email.equals("")) throw new IllegalArgumentException("Erro: email invalido");
        this.email = email;
    }

    public void setSenha(String senha) throws IllegalArgumentException {
        if (senha.equals("")) throw new IllegalArgumentException("Erro: senha invalida");
        this.senha = senha;
    }
}