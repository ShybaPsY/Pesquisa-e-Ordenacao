public class NodoEstado {
    private String nome;
    private ListaCidades cidades;
    private NodoEstado proximo;

    public NodoEstado(String nome) {
        this.nome = nome;
        this.cidades = new ListaCidades();
        this.proximo = null;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public ListaCidades getCidades() {
        return cidades;
    }

    public void setCidades(ListaCidades cidades) {
        this.cidades = cidades;
    }

    public NodoEstado getProximo() {
        return proximo;
    }

    public void setProximo(NodoEstado proximo) {
        this.proximo = proximo;
    }
}
