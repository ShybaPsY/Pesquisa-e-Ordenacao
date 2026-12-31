public class ArvorePatricia
{
    private Nodo raiz;

    public ArvorePatricia()
    {
        raiz = null;
    }

    private char letraNaPosicao(String palavra, int pos)
    {
        char letra = '\0';
        if(pos >= 1 && pos <= palavra.length())
            letra = palavra.charAt(pos - 1);
        return letra;
    }

    private int primeiraDiferenca(String palavraA, String palavraB)
    {
        int pos = 1;
        while(letraNaPosicao(palavraA, pos) != '\0' && letraNaPosicao(palavraB, pos) != '\0'
              && letraNaPosicao(palavraA, pos) == letraNaPosicao(palavraB, pos))
            pos++;
        if(letraNaPosicao(palavraA, pos) == letraNaPosicao(palavraB, pos))
            pos = 0;
        return pos;
    }

    private Nodo folha(String palavra)
    {
        Nodo n = new Nodo();
        n.palavra = palavra;
        n.numero = 0;
        return n;
    }

    private String representante(String palavra)
    {
        Nodo atual = raiz;
        String ultima = null;
        while(atual != null)
        {
            if(atual.palavra != null)
                ultima = atual.palavra;
            if(atual.ehFolha())
                atual = null;
            else
            {
                char letra = letraNaPosicao(palavra, atual.numero);
                int i = (letra == '\0') ? -1 : atual.ramoDe(letra);
                if(i < 0)
                    i = 0;
                atual = atual.ponteiros[i];
            }
        }
        return ultima;
    }

    public void inserir(String palavra)
    {
        if(raiz == null)
        {
            raiz = new Nodo();
            raiz.numero = 1;
            raiz.addRamo(palavra.charAt(0), folha(palavra));
        }
        else if(!buscar(palavra))
        {
            String referencia = representante(palavra);
            int posDif = primeiraDiferenca(palavra, referencia);
            if(posDif != 0)
            {
                char letraNova = letraNaPosicao(palavra, posDif);
                char letraRef = letraNaPosicao(referencia, posDif);
                int posNo = (letraNova == '\0' || letraRef == '\0') ? posDif - 1 : posDif;

                Nodo pai = null, atual = raiz;
                int slot = -1;
                boolean inserido = false;
                boolean descendo = true;
                while(descendo)
                {
                    if(atual.ehFolha())
                        descendo = false;
                    else if(atual.numero > posNo)
                        descendo = false;
                    else
                    {
                        char letra = letraNaPosicao(palavra, atual.numero);
                        int i = (letra == '\0') ? -1 : atual.ramoDe(letra);
                        if(i < 0)
                        {
                            if(letra == '\0')
                                atual.palavra = palavra;
                            else
                                atual.addRamo(letra, folha(palavra));
                            inserido = true;
                            descendo = false;
                        }
                        else
                        {
                            pai = atual;
                            slot = i;
                            atual = atual.ponteiros[i];
                        }
                    }
                }

                if(!inserido)
                {
                    Nodo novo = new Nodo();
                    novo.numero = posNo;
                    if(letraNova == '\0')
                    {
                        novo.palavra = palavra;
                        novo.addRamo(palavra.charAt(posNo - 1), atual);
                    }
                    else if(letraRef == '\0')
                    {
                        novo.palavra = referencia;
                        novo.addRamo(palavra.charAt(posNo - 1), folha(palavra));
                    }
                    else
                    {
                        novo.addRamo(letraRef, atual);
                        novo.addRamo(letraNova, folha(palavra));
                    }

                    if(pai == null)
                        raiz = novo;
                    else
                        pai.ponteiros[slot] = novo;
                }
            }
        }
    }

    public void exibirPalavras()
    {
        if(raiz == null)
            System.out.println("(arvore vazia)");
        else
        {
            Pilha p = new Pilha();
            p.empilhar(raiz);
            while(!p.vazia())
            {
                Nodo n = p.desempilhar();
                if(n.palavra != null)
                    System.out.println(n.palavra);
                for(int i = n.qtd - 1; i >= 0; i--)
                    p.empilhar(n.ponteiros[i]);
            }
        }
    }

    public boolean buscar(String palavra)
    {
        Nodo atual = raiz;
        boolean achou = false;
        boolean procurando = true;
        while(atual != null && procurando)
        {
            if(atual.palavra != null && atual.palavra.equals(palavra))
            {
                achou = true;
                procurando = false;
            }
            else if(atual.ehFolha())
                procurando = false;
            else
            {
                char letra = letraNaPosicao(palavra, atual.numero);
                int i = (letra == '\0') ? -1 : atual.ramoDe(letra);
                if(i < 0)
                    procurando = false;
                else
                    atual = atual.ponteiros[i];
            }
        }
        return achou;
    }

    public void exibirNiveis()
    {
        if(raiz == null)
            System.out.println("(arvore vazia)");
        else
        {
            Fila f = new Fila();
            f.enfileirar(raiz);
            int nivel = 0;
            while(!f.vazia())
            {
                int qtdNivel = f.tamanho();
                System.out.println("Nivel " + nivel + ":");
                for(int k = 0; k < qtdNivel; k++)
                {
                    Nodo n = f.desenfileirar();
                    imprimirNo(n);
                    for(int i = 0; i < n.qtd; i++)
                        f.enfileirar(n.ponteiros[i]);
                }
                nivel++;
            }
        }
    }

    private void imprimirNo(Nodo n)
    {
        System.out.print("   ");
        if(n.ehFolha())
            System.out.print("folha");
        else
        {
            System.out.print("interno [");
            for(int i = 0; i < n.qtd; i++)
            {
                System.out.print(n.letras[i]);
                if(i < n.qtd - 1)
                    System.out.print(" ");
            }
            System.out.print("] numero=" + n.numero);
        }
        if(n.palavra != null)
            System.out.print("  palavra=\"" + n.palavra + "\"");
        System.out.println();
    }
}
