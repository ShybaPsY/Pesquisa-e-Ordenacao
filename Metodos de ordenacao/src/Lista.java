
public class Lista
{
    protected No inicio;
    protected No fim;
    protected int tl;

    public Lista()
    {
        inicializa();
    }

    public void inicializa()
    {
        inicio = null;
        fim = null;
        tl = 0;
    }

    public void inserirNoInicio(int info)
    {
        No novo = new No(null, inicio, info);
        if (inicio != null)
            inicio.setAnt(novo);
        else
            fim = novo;
        inicio = novo;
        tl++;
    }

    public void inserirNoFinal(int info)
    {
        No novo = new No(fim, null, info);
        if (fim != null)
            fim.setProx(novo);
        else
            inicio = novo;
        fim = novo;
        tl++;
    }

    public void exibir()
    {
        No atual = inicio;
        while (atual != null)
        {
            System.out.print(atual.getInfo() + " ");
            atual = atual.getProx();
        }
        System.out.println();
    }

    public No busca_exaustiva(int info)
    {
        No atual = inicio;
        while (atual != null)
        {
            if (atual.getInfo() == info)
                return atual;
            atual = atual.getProx();
        }
        return null;
    }

    public void remover(int info)
    {
        No atual = busca_exaustiva(info);
        if (atual == null)
            return;
        if (atual.getAnt() != null)
            atual.getAnt().setProx(atual.getProx());
        else
            inicio = atual.getProx();
        if (atual.getProx() != null)
            atual.getProx().setAnt(atual.getAnt());
        else
            fim = atual.getAnt();
        tl--;
    }
}
