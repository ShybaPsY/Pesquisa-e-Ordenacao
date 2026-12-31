public class ArvoreBMais
{
    private No raiz;

    public ArvoreBMais()
    {
        raiz = null;
    }

    private int minChaves()
    {
        return (No.n + 1) / 2 - 1;
    }

    private int posicaoDescida(No no, int info)
    {
        int pos = 0;
        while(pos < no.getTl() && info >= no.getvInfo(pos))
            pos++;
        return pos;
    }

    private No navegarAteFolha(int info)
    {
        No aux = raiz;
        while(!aux.isFolha())
            aux = aux.getvLig(posicaoDescida(aux, info));
        return aux;
    }

    private No localizarPai(No filho)
    {
        No aux = raiz, pai = null;
        int info = filho.getvInfo(0);
        while(aux != filho)
        {
            pai = aux;
            aux = aux.getvLig(posicaoDescida(aux, info));
        }
        return pai;
    }

    private int posicaoFilho(No pai, No filho)
    {
        int i = 0;
        while(i <= pai.getTl() && pai.getvLig(i) != filho)
            i++;
        return i;
    }

    public void inserir(int info, int posArq)
    {
        if(raiz == null)
        {
            raiz = new No(true);
            raiz.setvInfo(0, info);
            raiz.setvPos(0, posArq);
            raiz.setTl(1);
        }
        else
        {
            No folha = navegarAteFolha(info);
            int pos = folha.procurarPosicao(info);
            folha.remanejarFolha(pos);
            folha.setvInfo(pos, info);
            folha.setvPos(pos, posArq);
            folha.setTl(folha.getTl() + 1);
            if(folha.getTl() > No.n - 1)
                split(folha);
        }
    }

    private void split(No no)
    {
        No pai = localizarPai(no);
        No novo = new No(no.isFolha());
        int separador;

        if(no.isFolha())
        {
            int meio = No.n / 2;
            int j = 0;
            for(int i = meio; i < no.getTl(); i++)
            {
                novo.setvInfo(j, no.getvInfo(i));
                novo.setvPos(j, no.getvPos(i));
                j++;
            }
            novo.setTl(no.getTl() - meio);
            no.setTl(meio);
            novo.setProx(no.getProx());
            no.setProx(novo);
            separador = novo.getvInfo(0);
        }
        else
        {
            int meio = (No.n + 1) / 2 - 1;
            separador = no.getvInfo(meio);
            int j = 0;
            for(int i = meio + 1; i < no.getTl(); i++)
            {
                novo.setvInfo(j, no.getvInfo(i));
                j++;
            }
            int p = 0;
            for(int i = meio + 1; i <= no.getTl(); i++)
            {
                novo.setvLig(p, no.getvLig(i));
                p++;
            }
            novo.setTl(no.getTl() - meio - 1);
            no.setTl(meio);
        }

        if(pai == null)
        {
            No novaRaiz = new No(false);
            novaRaiz.setvInfo(0, separador);
            novaRaiz.setvLig(0, no);
            novaRaiz.setvLig(1, novo);
            novaRaiz.setTl(1);
            raiz = novaRaiz;
        }
        else
        {
            int pos = pai.procurarPosicao(separador);
            pai.remanejarInterno(pos);
            pai.setvInfo(pos, separador);
            pai.setvLig(pos + 1, novo);
            pai.setTl(pai.getTl() + 1);
            if(pai.getTl() > No.n - 1)
                split(pai);
        }
    }

    public void excluir(int info)
    {
        if(raiz != null)
        {
            No folha = navegarAteFolha(info);
            int pos = folha.procurarPosicao(info);
            if(pos < folha.getTl() && folha.getvInfo(pos) == info)
            {
                folha.removerChaveFolha(pos);
                if(folha == raiz)
                {
                    if(folha.getTl() == 0)
                        raiz = null;
                }
                else if(folha.getTl() < minChaves())
                    redistribuir_concatenar(folha);
            }
        }
    }

    private void redistribuir_concatenar(No no)
    {
        No pai = localizarPai(no);
        int posFilho = posicaoFilho(pai, no);
        No irmaEsq = (posFilho > 0) ? pai.getvLig(posFilho - 1) : null;
        No irmaDir = (posFilho < pai.getTl()) ? pai.getvLig(posFilho + 1) : null;

        if(no.isFolha())
        {
            if(irmaEsq != null && irmaEsq.getTl() > minChaves())
            {
                no.remanejarFolha(0);
                no.setvInfo(0, irmaEsq.getvInfo(irmaEsq.getTl() - 1));
                no.setvPos(0, irmaEsq.getvPos(irmaEsq.getTl() - 1));
                no.setTl(no.getTl() + 1);
                irmaEsq.setTl(irmaEsq.getTl() - 1);
                pai.setvInfo(posFilho - 1, no.getvInfo(0));
            }
            else if(irmaDir != null && irmaDir.getTl() > minChaves())
            {
                no.setvInfo(no.getTl(), irmaDir.getvInfo(0));
                no.setvPos(no.getTl(), irmaDir.getvPos(0));
                no.setTl(no.getTl() + 1);
                irmaDir.removerChaveFolha(0);
                pai.setvInfo(posFilho, irmaDir.getvInfo(0));
            }
            else
            {
                if(irmaEsq != null)
                {
                    for(int i = 0; i < no.getTl(); i++)
                    {
                        irmaEsq.setvInfo(irmaEsq.getTl(), no.getvInfo(i));
                        irmaEsq.setvPos(irmaEsq.getTl(), no.getvPos(i));
                        irmaEsq.setTl(irmaEsq.getTl() + 1);
                    }
                    irmaEsq.setProx(no.getProx());
                    pai.removerChaveInterno(posFilho - 1);
                }
                else
                {
                    for(int i = 0; i < irmaDir.getTl(); i++)
                    {
                        no.setvInfo(no.getTl(), irmaDir.getvInfo(i));
                        no.setvPos(no.getTl(), irmaDir.getvPos(i));
                        no.setTl(no.getTl() + 1);
                    }
                    no.setProx(irmaDir.getProx());
                    pai.removerChaveInterno(posFilho);
                }
                ajustarPai(pai);
            }
        }
        else
        {
            if(irmaEsq != null && irmaEsq.getTl() > minChaves())
            {
                no.abrirFrente();
                no.setvInfo(0, pai.getvInfo(posFilho - 1));
                no.setvLig(0, irmaEsq.getvLig(irmaEsq.getTl()));
                no.setTl(no.getTl() + 1);
                pai.setvInfo(posFilho - 1, irmaEsq.getvInfo(irmaEsq.getTl() - 1));
                irmaEsq.setTl(irmaEsq.getTl() - 1);
            }
            else if(irmaDir != null && irmaDir.getTl() > minChaves())
            {
                no.setvInfo(no.getTl(), pai.getvInfo(posFilho));
                no.setvLig(no.getTl() + 1, irmaDir.getvLig(0));
                no.setTl(no.getTl() + 1);
                pai.setvInfo(posFilho, irmaDir.getvInfo(0));
                irmaDir.removerFrenteInterno();
            }
            else
            {
                if(irmaEsq != null)
                {
                    int a = irmaEsq.getTl();
                    irmaEsq.setvInfo(a, pai.getvInfo(posFilho - 1));
                    irmaEsq.setvLig(a + 1, no.getvLig(0));
                    for(int i = 0; i < no.getTl(); i++)
                    {
                        irmaEsq.setvInfo(a + 1 + i, no.getvInfo(i));
                        irmaEsq.setvLig(a + 2 + i, no.getvLig(i + 1));
                    }
                    irmaEsq.setTl(a + 1 + no.getTl());
                    pai.removerChaveInterno(posFilho - 1);
                }
                else
                {
                    int a = no.getTl();
                    no.setvInfo(a, pai.getvInfo(posFilho));
                    no.setvLig(a + 1, irmaDir.getvLig(0));
                    for(int i = 0; i < irmaDir.getTl(); i++)
                    {
                        no.setvInfo(a + 1 + i, irmaDir.getvInfo(i));
                        no.setvLig(a + 2 + i, irmaDir.getvLig(i + 1));
                    }
                    no.setTl(a + 1 + irmaDir.getTl());
                    pai.removerChaveInterno(posFilho);
                }
                ajustarPai(pai);
            }
        }
    }

    private void ajustarPai(No pai)
    {
        if(pai == raiz)
        {
            if(pai.getTl() == 0)
                raiz = pai.getvLig(0);
        }
        else if(pai.getTl() < minChaves())
            redistribuir_concatenar(pai);
    }

    public void exibirFolhas()
    {
        if(raiz == null)
            System.out.println("(arvore vazia)");
        else
        {
            No aux = raiz;
            while(!aux.isFolha())
                aux = aux.getvLig(0);

            while(aux != null)
            {
                System.out.print("[");
                for(int i = 0; i < aux.getTl(); i++)
                {
                    System.out.print(aux.getvInfo(i));
                    if(i < aux.getTl() - 1)
                        System.out.print(" ");
                }
                System.out.print("]");
                if(aux.getProx() != null)
                    System.out.print(" -> ");
                aux = aux.getProx();
            }
            System.out.println();
        }
    }

    public void in_ordem()
    {
        in_ordem(raiz);
        System.out.println();
    }

    private void in_ordem(No no)
    {
        if(no != null)
        {
            if(no.isFolha())
            {
                for(int i = 0; i < no.getTl(); i++)
                    System.out.print(no.getvInfo(i) + " ");
            }
            else
            {
                for(int i = 0; i <= no.getTl(); i++)
                    in_ordem(no.getvLig(i));
            }
        }
    }
}
