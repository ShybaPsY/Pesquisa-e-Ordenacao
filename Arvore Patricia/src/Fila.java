public class Fila
{
    private Nodo[] dados;
    private int ini, fim, tam;

    public Fila()
    {
        dados = new Nodo[16];
        ini = 0;
        fim = 0;
        tam = 0;
    }

    public boolean vazia()
    {
        return tam == 0;
    }

    public int tamanho()
    {
        return tam;
    }

    public void enfileirar(Nodo n)
    {
        if(tam == dados.length)
        {
            Nodo[] novo = new Nodo[dados.length * 2];
            for(int i = 0; i < tam; i++)
                novo[i] = dados[(ini + i) % dados.length];
            dados = novo;
            ini = 0;
            fim = tam;
        }
        dados[fim] = n;
        fim = (fim + 1) % dados.length;
        tam++;
    }

    public Nodo desenfileirar()
    {
        Nodo n = dados[ini];
        ini = (ini + 1) % dados.length;
        tam--;
        return n;
    }
}
