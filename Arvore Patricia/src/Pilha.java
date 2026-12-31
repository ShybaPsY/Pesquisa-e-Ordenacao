public class Pilha
{
    private Nodo[] dados;
    private int topo;

    public Pilha()
    {
        dados = new Nodo[16];
        topo = 0;
    }

    public boolean vazia()
    {
        return topo == 0;
    }

    public void empilhar(Nodo n)
    {
        if(topo == dados.length)
        {
            Nodo[] novo = new Nodo[dados.length * 2];
            for(int i = 0; i < topo; i++)
                novo[i] = dados[i];
            dados = novo;
        }
        dados[topo++] = n;
    }

    public Nodo desempilhar()
    {
        return dados[--topo];
    }
}
