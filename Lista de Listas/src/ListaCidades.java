public class ListaCidades {
    private NodoCidade inicio;

    public ListaCidades() {
        this.inicio = null;
    }

    public NodoCidade getInicio() {
        return inicio;
    }

    // Comparar duas strings manualmente (retorna <0, 0 ou >0)
    private int comparar(String a, String b) {
        int i = 0;
        while (i < a.length() && i < b.length()) {
            if (a.charAt(i) != b.charAt(i)) {
                return a.charAt(i) - b.charAt(i);
            }
            i++;
        }
        return a.length() - b.length();
    }

    // Inserir cidade ao final (tipo Fila)
    public void inserirFinal(String nome) {
        NodoCidade novo = new NodoCidade(nome);
        if (inicio == null) {
            inicio = novo;
        } else {
            NodoCidade atual = inicio;
            while (atual.getProximo() != null) {
                atual = atual.getProximo();
            }
            atual.setProximo(novo);
        }
    }

    // Buscar cidade retornando o nodo ou null
    public NodoCidade buscar(String nome) {
        NodoCidade atual = inicio;
        while (atual != null) {
            if (atual.getNome().equals(nome)) {
                return atual;
            }
            atual = atual.getProximo();
        }
        return null;
    }

    // Ordenar cidades (Insercao Direta)
    public void ordenar() {
        NodoCidade ordenada = null;
        NodoCidade atual = inicio;
        while (atual != null) {
            NodoCidade proximo = atual.getProximo();
            if (ordenada == null || comparar(atual.getNome(), ordenada.getNome()) <= 0) {
                atual.setProximo(ordenada);
                ordenada = atual;
            } else {
                NodoCidade aux = ordenada;
                while (aux.getProximo() != null && comparar(aux.getProximo().getNome(), atual.getNome()) < 0) {
                    aux = aux.getProximo();
                }
                atual.setProximo(aux.getProximo());
                aux.setProximo(atual);
            }
            atual = proximo;
        }
        inicio = ordenada;
    }

    // Listar todas as cidades
    public void listar() {
        NodoCidade atual = inicio;
        while (atual != null) {
            System.out.println("  - " + atual.getNome());
            atual = atual.getProximo();
        }
    }
}
