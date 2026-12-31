public class NodoLista extends Nodo {
    private Nodo cabeca;
    private NodoLista prox;

    public NodoLista() {
        this.cabeca = null;
        this.prox = null;
    }

    public Nodo getCabeca() {
        return cabeca;
    }

    public void setCabeca(Nodo cabeca) {
        this.cabeca = cabeca;
    }

    public NodoLista getProx() {
        return prox;
    }

    public void setProx(NodoLista prox) {
        this.prox = prox;
    }
}
