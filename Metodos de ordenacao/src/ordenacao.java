

public class ordenacao extends Lista
{

    private No getNo(int pos)
    {
        No atual = inicio;
        for (int i = 0; i < pos; i++)
            atual = atual.getProx();
        return atual;
    }

    public void insercaoDireta()
    {
        if (inicio == null)
            return;
        No atual = inicio.getProx();
        while (atual != null)
        {
            int aux = atual.getInfo();
            No ant = atual.getAnt();
            while (ant != null && ant.getInfo() > aux)
            {
                ant.getProx().setInfo(ant.getInfo());
                ant = ant.getAnt();
            }
            if (ant == null)
                inicio.setInfo(aux);
            else
                ant.getProx().setInfo(aux);
            atual = atual.getProx();
        }
    }

    public void insercaoBinaria()
    {
        if (inicio == null)
            return;
        No atual = inicio.getProx();
        int posAtual = 1;
        while (atual != null)
        {
            int aux = atual.getInfo();
            int esq = 0, dir = posAtual - 1, meio;
            while (esq <= dir)
            {
                meio = (esq + dir) / 2;
                No noMeio = getNo(meio);
                if (noMeio.getInfo() > aux)
                    dir = meio - 1;
                else
                    esq = meio + 1;
            }
            No ant = atual.getAnt();
            while (ant != null && ant != (esq > 0 ? getNo(esq - 1) : null))
            {
                ant.getProx().setInfo(ant.getInfo());
                ant = ant.getAnt();
            }
            getNo(esq).setInfo(aux);
            posAtual++;
            atual = atual.getProx();
        }
    }

    public void selecaoDireta()
    {
        No atual = inicio;
        while (atual != null)
        {
            No menor = atual;
            No busca = atual.getProx();
            while (busca != null)
            {
                if (busca.getInfo() < menor.getInfo())
                    menor = busca;
                busca = busca.getProx();
            }
            if (menor != atual)
            {
                int aux = atual.getInfo();
                atual.setInfo(menor.getInfo());
                menor.setInfo(aux);
            }
            atual = atual.getProx();
        }
    }

    public void bolha()
    {
        No limFim = null;
        boolean flag = true;
        while (limFim != inicio && flag)
        {
            flag = false;
            No atual = inicio;
            while (atual.getProx() != limFim)
            {
                if (atual.getInfo() > atual.getProx().getInfo())
                {
                    int aux = atual.getInfo();
                    atual.setInfo(atual.getProx().getInfo());
                    atual.getProx().setInfo(aux);
                    flag = true;
                }
                atual = atual.getProx();
            }
            limFim = atual;
        }
    }

    public void shake()
    {
        No limInicio = inicio, limFim = fim;
        boolean flag = true;
        while (limInicio != limFim && flag)
        {
            flag = false;
            No atual = limInicio;
            while (atual != limFim)
            {
                if (atual.getInfo() > atual.getProx().getInfo())
                {
                    int aux = atual.getInfo();
                    atual.setInfo(atual.getProx().getInfo());
                    atual.getProx().setInfo(aux);
                    flag = true;
                }
                atual = atual.getProx();
            }
            limFim = limFim.getAnt();
            if (!flag)
                break;
            atual = limFim;
            while (atual != limInicio)
            {
                if (atual.getInfo() < atual.getAnt().getInfo())
                {
                    int aux = atual.getInfo();
                    atual.setInfo(atual.getAnt().getInfo());
                    atual.getAnt().setInfo(aux);
                    flag = true;
                }
                atual = atual.getAnt();
            }
            if (limInicio != limFim)
                limInicio = limInicio.getProx();
        }
    }

    private int distancia(int tl)
    {
        int distancia = 1;
        while (distancia < tl)
            distancia = distancia * 3 + 1;
        return distancia / 3;
    }

    public void shell()
    {
        int dist = distancia(tl);
        while (dist > 0)
        {
            for (int i = dist; i < tl; i++)
            {
                No atual = getNo(i);
                int aux = atual.getInfo();
                int pos = i;
                while (pos >= dist && getNo(pos - dist).getInfo() > aux)
                {
                    getNo(pos).setInfo(getNo(pos - dist).getInfo());
                    pos = pos - dist;
                }
                getNo(pos).setInfo(aux);
            }
            dist = dist / 3;
        }
    }

    public void heap()
    {
        int tl2 = tl, pai, f1, f2, maiorF, aux;
        while (tl2 > 1)
        {
            for (pai = tl2 / 2 - 1; pai >= 0; pai--)
            {
                f1 = 2 * pai + 1;
                f2 = f1 + 1;
                maiorF = f1;
                if (f2 < tl2 && getNo(f2).getInfo() > getNo(f1).getInfo())
                    maiorF = f2;
                if (getNo(maiorF).getInfo() > getNo(pai).getInfo())
                {
                    aux = getNo(maiorF).getInfo();
                    getNo(maiorF).setInfo(getNo(pai).getInfo());
                    getNo(pai).setInfo(aux);
                }
            }
            tl2--;
            aux = getNo(0).getInfo();
            getNo(0).setInfo(getNo(tl2).getInfo());
            getNo(tl2).setInfo(aux);
        }
    }

    public void quickSemPivo()
    {
        quickRecSemPivo(inicio, fim);
    }

    private void quickRecSemPivo(No esq, No dir)
    {
        if (esq == null || dir == null || esq == dir || esq.getAnt() == dir)
            return;
        No pivo = esq;
        No i = esq.getProx(), j = dir;
        while (i != null && i != j && i.getAnt() != j)
        {
            while (i != dir.getProx() && i.getInfo() <= pivo.getInfo())
                i = i.getProx();
            while (j != esq && j.getInfo() > pivo.getInfo())
                j = j.getAnt();
            if (i != null && i != j && i.getAnt() != j)
            {
                int aux = i.getInfo();
                i.setInfo(j.getInfo());
                j.setInfo(aux);
            }
        }
        if (pivo.getInfo() > j.getInfo())
        {
            int aux = pivo.getInfo();
            pivo.setInfo(j.getInfo());
            j.setInfo(aux);
        }
        if (j.getAnt() != null && j != esq)
            quickRecSemPivo(esq, j.getAnt());
        if (j.getProx() != null && j != dir)
            quickRecSemPivo(j.getProx(), dir);
    }

    public void quickComPivo()
    {
        quickRecComPivo(inicio, fim);
    }

    private No getMeio(No esq, No dir)
    {
        No lento = esq, rapido = esq;
        while (rapido != dir && rapido.getProx() != dir)
        {
            lento = lento.getProx();
            rapido = rapido.getProx().getProx();
        }
        return lento;
    }

    private void medianaDeTres(No esq, No dir)
    {
        No meio = getMeio(esq, dir);
        if (meio.getInfo() < esq.getInfo())
        {
            int aux = meio.getInfo();
            meio.setInfo(esq.getInfo());
            esq.setInfo(aux);
        }
        if (dir.getInfo() < esq.getInfo())
        {
            int aux = dir.getInfo();
            dir.setInfo(esq.getInfo());
            esq.setInfo(aux);
        }
        if (dir.getInfo() < meio.getInfo())
        {
            int aux = dir.getInfo();
            dir.setInfo(meio.getInfo());
            meio.setInfo(aux);
        }
        int aux = meio.getInfo();
        meio.setInfo(esq.getInfo());
        esq.setInfo(aux);
    }

    private void quickRecComPivo(No esq, No dir)
    {
        if (esq == null || dir == null || esq == dir || esq.getAnt() == dir)
            return;
        medianaDeTres(esq, dir);
        No pivo = esq;
        No i = esq.getProx(), j = dir;
        while (i != null && i != j && i.getAnt() != j)
        {
            while (i != dir.getProx() && i.getInfo() <= pivo.getInfo())
                i = i.getProx();
            while (j != esq && j.getInfo() > pivo.getInfo())
                j = j.getAnt();
            if (i != null && i != j && i.getAnt() != j)
            {
                int aux = i.getInfo();
                i.setInfo(j.getInfo());
                j.setInfo(aux);
            }
        }
        if (pivo.getInfo() > j.getInfo())
        {
            int aux = pivo.getInfo();
            pivo.setInfo(j.getInfo());
            j.setInfo(aux);
        }
        if (j.getAnt() != null && j != esq)
            quickRecComPivo(esq, j.getAnt());
        if (j.getProx() != null && j != dir)
            quickRecComPivo(j.getProx(), dir);
    }

    public void merge()
    {
        int seq = 1;
        while (seq < tl)
        {
            No atual = inicio;
            while (atual != null)
            {
                No ini1 = atual;
                No ini2 = atual;
                for (int k = 0; k < seq && ini2 != null; k++)
                    ini2 = ini2.getProx();
                if (ini2 == null)
                    break;
                int i = 0, j = 0;
                No a = ini1, b = ini2;
                int tam = seq;
                int valores[] = new int[2 * seq];
                int idx = 0;
                while (i < tam && a != ini2 && j < tam && b != null)
                {
                    if (a.getInfo() <= b.getInfo())
                    {
                        valores[idx++] = a.getInfo();
                        a = a.getProx();
                        i++;
                    }
                    else
                    {
                        valores[idx++] = b.getInfo();
                        b = b.getProx();
                        j++;
                    }
                }
                while (i < tam && a != ini2)
                {
                    valores[idx++] = a.getInfo();
                    a = a.getProx();
                    i++;
                }
                while (j < tam && b != null)
                {
                    valores[idx++] = b.getInfo();
                    b = b.getProx();
                    j++;
                }
                No temp = ini1;
                for (int v = 0; v < idx; v++)
                {
                    temp.setInfo(valores[v]);
                    temp = temp.getProx();
                }
                atual = b;
            }
            seq = seq * 2;
        }
    }

    public void mergeSort() //SEGUNDA IMPLEMENTACAO
    {
        mergeMelhor(inicio, fim);
    }

    private void mergeMelhor(No esq, No dir)
    {
        if (esq == null || dir == null || esq == dir)
            return;
        No meio = getMeio(esq, dir);
        mergeMelhor(esq, meio);
        mergeMelhor(meio.getProx(), dir);
        fusaoMerge(esq, meio, meio.getProx(), dir);
    }

    private void fusaoMerge(No ini1, No fim1, No ini2, No fim2)
    {
        int tam = 0;
        No temp = ini1;
        while (temp != fim2.getProx())
        {
            tam++;
            temp = temp.getProx();
        }
        int aux[] = new int[tam];
        int k = 0;
        No a = ini1, b = ini2;
        boolean aOk = true, bOk = true;
        while (aOk && bOk)
        {
            if (a.getInfo() <= b.getInfo())
            {
                aux[k++] = a.getInfo();
                if (a == fim1)
                    aOk = false;
                else
                    a = a.getProx();
            }
            else
            {
                aux[k++] = b.getInfo();
                if (b == fim2)
                    bOk = false;
                else
                    b = b.getProx();
            }
        }
        while (aOk)
        {
            aux[k++] = a.getInfo();
            if (a == fim1)
                aOk = false;
            else
                a = a.getProx();
        }
        while (bOk)
        {
            aux[k++] = b.getInfo();
            if (b == fim2)
                bOk = false;
            else
                b = b.getProx();
        }
        temp = ini1;
        for (int i = 0; i < k; i++)
        {
            temp.setInfo(aux[i]);
            temp = temp.getProx();
        }
    }

    public void counting()
    {
        if (inicio == null)
            return;
        No atual = inicio;
        int min = atual.getInfo(), max = atual.getInfo();
        atual = atual.getProx();
        while (atual != null)
        {
            if (atual.getInfo() < min)
                min = atual.getInfo();
            if (atual.getInfo() > max)
                max = atual.getInfo();
            atual = atual.getProx();
        }
        int range = max - min + 1;
        int count[] = new int[range];
        atual = inicio;
        while (atual != null)
        {
            count[atual.getInfo() - min]++;
            atual = atual.getProx();
        }
        atual = inicio;
        for (int i = 0; i < range; i++)
        {
            while (count[i] > 0)
            {
                atual.setInfo(i + min);
                atual = atual.getProx();
                count[i]--;
            }
        }
    }

    public void bucket()
    {
        if (inicio == null)
            return;
        No atual = inicio;
        int min = atual.getInfo(), max = atual.getInfo();
        atual = atual.getProx();
        while (atual != null)
        {
            if (atual.getInfo() < min)
                min = atual.getInfo();
            if (atual.getInfo() > max)
                max = atual.getInfo();
            atual = atual.getProx();
        }
        int numBaldes = tl;
        int baldes[][] = new int[numBaldes][tl];
        int tamBaldes[] = new int[numBaldes];
        atual = inicio;
        while (atual != null)
        {
            int idx = (int) ((long)(atual.getInfo() - min) * (numBaldes - 1) / (max - min == 0 ? 1 : max - min));
            baldes[idx][tamBaldes[idx]++] = atual.getInfo();
            atual = atual.getProx();
        }
        for (int i = 0; i < numBaldes; i++)
        {
            for (int j = 1; j < tamBaldes[i]; j++)
            {
                int aux = baldes[i][j];
                int k = j - 1;
                while (k >= 0 && baldes[i][k] > aux)
                {
                    baldes[i][k + 1] = baldes[i][k];
                    k--;
                }
                baldes[i][k + 1] = aux;
            }
        }
        atual = inicio;
        for (int i = 0; i < numBaldes; i++)
        {
            for (int j = 0; j < tamBaldes[i]; j++)
            {
                atual.setInfo(baldes[i][j]);
                atual = atual.getProx();
            }
        }
    }

    public void radix()
    {
        if (inicio == null)
            return;
        No atual = inicio;
        int min = atual.getInfo(), max = atual.getInfo();
        atual = atual.getProx();
        while (atual != null)
        {
            if (atual.getInfo() < min)
                min = atual.getInfo();
            if (atual.getInfo() > max)
                max = atual.getInfo();
            atual = atual.getProx();
        }
        int exp = 1;
        int saida[] = new int[tl];
        while ((max - min) / exp > 0) //desconta o menor para funcionar com negativos
        {
            int count[] = new int[10];
            atual = inicio;
            while (atual != null)
            {
                count[((atual.getInfo() - min) / exp) % 10]++;
                atual = atual.getProx();
            }
            for (int i = 1; i < 10; i++)
                count[i] += count[i - 1];
            atual = fim;
            while (atual != null)
            {
                saida[count[((atual.getInfo() - min) / exp) % 10] - 1] = atual.getInfo();
                count[((atual.getInfo() - min) / exp) % 10]--;
                atual = atual.getAnt();
            }
            atual = inicio;
            for (int i = 0; i < tl; i++)
            {
                atual.setInfo(saida[i]);
                atual = atual.getProx();
            }
            exp = exp * 10;
        }
    }

    public void comb()
    {
        int gap = tl;
        boolean flag = true;
        while (gap > 1 || flag)
        {
            gap = (int) (gap / 1.3);
            if (gap < 1)
                gap = 1;
            flag = false;
            No atual = inicio;
            for (int i = 0; i + gap < tl; i++)
            {
                No comp = getNo(i + gap);
                if (atual.getInfo() > comp.getInfo())
                {
                    int aux = atual.getInfo();
                    atual.setInfo(comp.getInfo());
                    comp.setInfo(aux);
                    flag = true;
                }
                atual = atual.getProx();
            }
        }
    }

    public void gnome()
    {
        if (inicio == null)
            return;
        No atual = inicio.getProx();
        while (atual != null)
        {
            if (atual.getAnt() == null || atual.getInfo() >= atual.getAnt().getInfo())
            {
                atual = atual.getProx();
            }
            else
            {
                int aux = atual.getInfo();
                atual.setInfo(atual.getAnt().getInfo());
                atual.getAnt().setInfo(aux);
                atual = atual.getAnt();
            }
        }
    }

    private void insercaoTim(No esq, No dir)
    {
        No atual = esq.getProx();
        while (atual != null && atual.getAnt() != dir)
        {
            int aux = atual.getInfo();
            No ant = atual.getAnt();
            while (ant != null && ant != esq.getAnt() && ant.getInfo() > aux)
            {
                ant.getProx().setInfo(ant.getInfo());
                ant = ant.getAnt();
            }
            if (ant == null || ant == esq.getAnt())
                esq.setInfo(aux);
            else
                ant.getProx().setInfo(aux);
            atual = atual.getProx();
        }
    }

    private void fusaoTim(No ini1, No fim1, No ini2, No fim2)
    {
        fusaoMerge(ini1, fim1, ini2, fim2);
    }

    public void tim()
    {
        int minRun = 32;
        if (tl < minRun)
            minRun = tl;
        No atual = inicio;
        int pos = 0;
        while (atual != null)
        {
            No fimRun = atual;
            int runLen = 1;
            while (fimRun.getProx() != null && runLen < minRun)
            {
                fimRun = fimRun.getProx();
                runLen++;
            }
            insercaoTim(atual, fimRun);
            atual = fimRun.getProx();
            pos = pos + runLen;
        }
        int tamanho = minRun;
        while (tamanho < tl)
        {
            atual = inicio;
            pos = 0;
            while (pos < tl)
            {
                No ini1 = atual;
                No fim1 = atual;
                int count = 1;
                while (count < tamanho && fim1.getProx() != null)
                {
                    fim1 = fim1.getProx();
                    count++;
                }
                No ini2 = fim1.getProx();
                if (ini2 == null)
                    break;
                No fim2 = ini2;
                count = 1;
                while (count < tamanho && fim2.getProx() != null)
                {
                    fim2 = fim2.getProx();
                    count++;
                }
                No proxBloco = fim2.getProx();
                fusaoTim(ini1, fim1, ini2, fim2);
                atual = proxBloco;
                pos = pos + 2 * tamanho;
            }
            tamanho = tamanho * 2;
        }
    }
}
