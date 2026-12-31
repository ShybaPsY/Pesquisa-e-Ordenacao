public class NodoCidade {
    private String nome;
    private NodoCidade proximo;

    public NodoCidade(String nome) {
        this.nome = nome;
        this.proximo = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public NodoCidade getProximo() {
        return proximo;
    }

    public void setProximo(NodoCidade proximo) {
        this.proximo = proximo;
    }
}
