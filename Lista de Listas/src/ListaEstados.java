public class ListaEstados {
    private NodoEstado inicio;

    public ListaEstados() {
        this.inicio = null;
    }

    public NodoEstado getInicio() {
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

    // a) Inserir par Estado,Cidade ao final (tipo Fila)
    public void inserir(String estado, String cidade) {
        NodoEstado nodoEstado = buscar(estado);
        if (nodoEstado == null) {
            nodoEstado = new NodoEstado(estado);
            if (inicio == null) {
                inicio = nodoEstado;
            } else {
                NodoEstado atual = inicio;
                while (atual.getProximo() != null) {
                    atual = atual.getProximo();
                }
                atual.setProximo(nodoEstado);
            }
        }
        nodoEstado.getCidades().inserirFinal(cidade);
    }

    // b) Ordenar Estados e suas Cidades (Insercao Direta)
    public void ordenar() {
        // Ordenar a lista de estados
        NodoEstado ordenada = null;
        NodoEstado atual = inicio;
        while (atual != null) {
            NodoEstado proximo = atual.getProximo();
            if (ordenada == null || comparar(atual.getNome(), ordenada.getNome()) <= 0) {
                atual.setProximo(ordenada);
                ordenada = atual;
            } else {
                NodoEstado aux = ordenada;
                while (aux.getProximo() != null && comparar(aux.getProximo().getNome(), atual.getNome()) < 0) {
                    aux = aux.getProximo();
                }
                atual.setProximo(aux.getProximo());
                aux.setProximo(atual);
            }
            atual = proximo;
        }
        inicio = ordenada;

        // Ordenar as cidades de cada estado
        atual = inicio;
        while (atual != null) {
            atual.getCidades().ordenar();
            atual = atual.getProximo();
        }
    }

    // c) Buscar Estado retornando o nodo ou null
    public NodoEstado buscar(String estado) {
        NodoEstado atual = inicio;
        while (atual != null) {
            if (atual.getNome().equals(estado)) {
                return atual;
            }
            atual = atual.getProximo();
        }
        return null;
    }

    // d) Listar todas as Cidades de um determinado Estado
    public void listarCidades(String estado) {
        NodoEstado nodo = buscar(estado);
        if (nodo != null) {
            System.out.println("Cidades de " + nodo.getNome() + ":");
            nodo.getCidades().listar();
        } else {
            System.out.println("Estado " + estado + " nao encontrado.");
        }
    }

    // e) Verificar se par Estado,Cidade existe
    public boolean verificar(String estado, String cidade) {
        NodoEstado nodoEstado = buscar(estado);
        if (nodoEstado != null) {
            return nodoEstado.getCidades().buscar(cidade) != null;
        }
        return false;
    }

    // Listar tudo
    public void listarTudo() {
        NodoEstado atual = inicio;
        while (atual != null) {
            System.out.println("Estado: " + atual.getNome());
            atual.getCidades().listar();
            System.out.println();
            atual = atual.getProximo();
        }
    }
}
