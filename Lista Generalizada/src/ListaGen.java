public class ListaGen {
    private NodoLista primeiro;

    public ListaGen() {
        this.primeiro = null;
    }

    public NodoLista getPrimeiro() {
        return primeiro;
    }

    public void setPrimeiro(NodoLista primeiro) {
        this.primeiro = primeiro;
    }

    // Constrói a lista generalizada a partir de uma string
    // Ex: "[aaa, [bbb, ccc], ddd, [eee, [ ], fff]]"
    public void construir(String str) {
        if (str.charAt(0) == '[' && str.charAt(str.length() - 1) == ']') {
            str = str.substring(1, str.length() - 1);
        }
        this.primeiro = construirNodos(str);
    }

    private NodoLista construirNodos(String str) {
        if (str.isEmpty()) {
            return null;
        }

        NodoLista primeiro = null;
        NodoLista ultimo = null;
        int i = 0;

        // Pula espaços e vírgulas iniciais
        while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == ',')) {
            i++;
        }

        while (i < str.length()) {
            NodoLista novoNodo = new NodoLista();

            if (str.charAt(i) == '[') {
                // É uma sublista - encontra o ] correspondente
                int nivel = 1;
                int inicio = i;
                i++;
                while (i < str.length() && nivel > 0) {
                    if (str.charAt(i) == '[') {
                        nivel++;
                    } else if (str.charAt(i) == ']') {
                        nivel--;
                    }
                    if (nivel > 0) {
                        i++;
                    }
                }
                String conteudoSublista = str.substring(inicio + 1, i);
                i++; // pula o ']'

                // Cria sublista recursivamente
                NodoLista sublistaPrimeiro = construirNodos(conteudoSublista);
                if (sublistaPrimeiro == null) {
                    // Lista vazia [ ] - cabeca fica null
                    novoNodo.setCabeca(null);
                } else {
                    novoNodo.setCabeca(sublistaPrimeiro);
                }
            } else {
                // É um átomo - lê até vírgula, espaço ou colchete
                int inicio = i;
                while (i < str.length() && str.charAt(i) != ',' && str.charAt(i) != '[' && str.charAt(i) != ']') {
                    i++;
                }
                String dado = str.substring(inicio, i).trim();
                if (!dado.isEmpty()) {
                    novoNodo.setCabeca(new NodoAtomo(dado));
                }
            }

            // Encadeia o nodo
            if (primeiro == null) {
                primeiro = novoNodo;
                ultimo = novoNodo;
            } else {
                ultimo.setProx(novoNodo);
                ultimo = novoNodo;
            }

            // Pula espaços e vírgulas para o próximo elemento
            while (i < str.length() && (str.charAt(i) == ' ' || str.charAt(i) == ',')) {
                i++;
            }
        }

        return primeiro;
    }

    // Percorre a lista e retorna a representação em string
    public String toString() {
        return "[" + nodosParaString(primeiro) + "]";
    }

    private String nodosParaString(NodoLista nodo) {
        if (nodo == null) {
            return " ";
        }

        String resultado = "";
        NodoLista atual = nodo;
        boolean primeiroElemento = true;

        while (atual != null) {
            if (!primeiroElemento) {
                resultado = resultado + ", ";
            }
            primeiroElemento = false;

            Nodo cabeca = atual.getCabeca();
            if (cabeca == null) {
                resultado = resultado + "[]";
            } else if (cabeca instanceof NodoAtomo) {
                resultado = resultado + ((NodoAtomo) cabeca).getDado();
            } else if (cabeca instanceof NodoLista) {
                resultado = resultado + "[" + nodosParaString((NodoLista) cabeca) + "]";
            }

            atual = atual.getProx();
        }

        return resultado;
    }
}
