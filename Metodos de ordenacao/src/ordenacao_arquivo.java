import java.io.RandomAccessFile;
import java.io.IOException;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Random;

class Registro
{
    public final int tf = 1022;
    private int numero;
    private char lixo[] = new char[tf];

    public Registro()
    {
    }

    public Registro(int numero)
    {
        this.numero = numero;
        for (int i = 0; i < tf; i++)
            lixo[i] = 'X';
    }

    public void gravaNoArq(RandomAccessFile arquivo)
    {
        try
        {
            arquivo.writeInt(numero);
            for (int i = 0; i < tf; i++)
                arquivo.writeChar(lixo[i]);
        } catch (IOException e)
        { }
    }

    public void leDoArq(RandomAccessFile arquivo)
    {
        try
        {
            numero = arquivo.readInt();
            for (int i = 0; i < tf; i++)
                lixo[i] = arquivo.readChar();
        } catch (IOException e)
        { }
    }

    public int getNumero()
    {
        return numero;
    }

    public void setNumero(int numero)
    {
        this.numero = numero;
    }

    static int length()
    {
        //int numero;                    4 bytes
        //char lixo[] = new char[1022]; 2044 bytes
        //--------------------------------------
        //                              2048 bytes
        return (2048);
    }
}

class Arquivo
{
    private RandomAccessFile arquivo;
    private int comp, mov;

    public Arquivo(String nomearquivo)
    {
        try
        {
            arquivo = new RandomAccessFile(nomearquivo, "rw");
        } catch (IOException e)
        { }
    }

    public void copiaArquivo(RandomAccessFile arquivoOrigem)
    {
        try
        {
            arquivoOrigem.seek(0);
            arquivo.seek(0);
            int tam = (int) (arquivoOrigem.length() / Registro.length());
            Registro reg = new Registro();
            for (int i = 0; i < tam; i++)
            {
                reg.leDoArq(arquivoOrigem);
                reg.gravaNoArq(arquivo);
            }
        } catch (IOException e)
        { }
    }

    public RandomAccessFile getFile()
    {
        return arquivo;
    }

    public void truncate(long pos)
    {
        try
        {
            arquivo.setLength(pos * Registro.length());
        } catch (IOException e)
        { }
    }

    public boolean eof()
    {
        boolean retorno = false;
        try
        {
            if (arquivo.getFilePointer() == arquivo.length())
                retorno = true;
        } catch (IOException e)
        { }
        return retorno;
    }

    public void seekArq(int pos)
    {
        try
        {
            arquivo.seek((long) pos * Registro.length());
        } catch (IOException e)
        { }
    }

    public int filesize()
    {
        int tam = 0;
        try
        {
            tam = (int) (arquivo.length() / Registro.length());
        } catch (IOException e)
        { }
        return tam;
    }

    public void initComp()
    {
        comp = 0;
    }

    public void initMov()
    {
        mov = 0;
    }

    public int getComp()
    {
        return comp;
    }

    public int getMov()
    {
        return mov;
    }

    private Registro leRegistro(int pos)
    {
        seekArq(pos);
        Registro reg = new Registro();
        reg.leDoArq(arquivo);
        return reg;
    }

    private void gravaRegistro(int pos, Registro reg)
    {
        seekArq(pos);
        reg.gravaNoArq(arquivo);
    }

    public void geraArquivoOrdenado()
    {
        truncate(0);
        for (int i = 1; i <= 1024; i++)
        {
            Registro reg = new Registro(i);
            seekArq(i - 1);
            reg.gravaNoArq(arquivo);
        }
    }

    public void geraArquivoReverso()
    {
        truncate(0);
        for (int i = 1024; i >= 1; i--)
        {
            Registro reg = new Registro(i);
            seekArq(1024 - i);
            reg.gravaNoArq(arquivo);
        }
    }

    public void geraArquivoRandomico()
    {
        truncate(0);
        Random rand = new Random();
        for (int i = 0; i < 1024; i++)
        {
            Registro reg = new Registro(rand.nextInt(10000) + 1);
            seekArq(i);
            reg.gravaNoArq(arquivo);
        }
    }

    public void insercaoDireta()
    {
        int n = filesize();
        for (int i = 1; i < n; i++)
        {
            Registro aux = leRegistro(i);
            mov++;
            int pos = i;
            Registro ant = leRegistro(pos - 1);
            comp++;
            while (pos > 0 && ant.getNumero() > aux.getNumero())
            {
                gravaRegistro(pos, ant);
                mov++;
                pos--;
                if (pos > 0)
                {
                    ant = leRegistro(pos - 1);
                    comp++;
                }
            }
            gravaRegistro(pos, aux);
            mov++;
        }
    }

    public void insercaoBinaria()
    {
        int n = filesize();
        for (int i = 1; i < n; i++)
        {
            Registro aux = leRegistro(i);
            mov++;
            int esq = 0, dir = i - 1, meio;
            while (esq <= dir)
            {
                meio = (esq + dir) / 2;
                Registro regMeio = leRegistro(meio);
                comp++;
                if (regMeio.getNumero() > aux.getNumero())
                    dir = meio - 1;
                else
                    esq = meio + 1;
            }
            for (int j = i; j > esq; j--)
            {
                Registro reg = leRegistro(j - 1);
                gravaRegistro(j, reg);
                mov++;
            }
            gravaRegistro(esq, aux);
            mov++;
        }
    }

    public void selecaoDireta()
    {
        int n = filesize();
        for (int i = 0; i < n - 1; i++)
        {
            int menor = i;
            for (int j = i + 1; j < n; j++)
            {
                Registro regJ = leRegistro(j);
                Registro regMenor = leRegistro(menor);
                comp++;
                if (regJ.getNumero() < regMenor.getNumero())
                    menor = j;
            }
            if (menor != i)
            {
                Registro regI = leRegistro(i);
                Registro regMenor = leRegistro(menor);
                gravaRegistro(i, regMenor);
                gravaRegistro(menor, regI);
                mov += 2;
            }
        }
    }

    public void bolha()
    {
        int n = filesize(), tl2 = n;
        boolean flag = true;
        while (tl2 > 1 && flag)
        {
            flag = false;
            for (int i = 0; i < tl2 - 1; i++)
            {
                Registro regI = leRegistro(i);
                Registro regI1 = leRegistro(i + 1);
                comp++;
                if (regI.getNumero() > regI1.getNumero())
                {
                    gravaRegistro(i, regI1);
                    gravaRegistro(i + 1, regI);
                    mov += 2;
                    flag = true;
                }
            }
            tl2--;
        }
    }

    public void shake()
    {
        int n = filesize(), limInicio = 0, limFim = n - 1;
        boolean flag = true;
        while (limInicio < limFim && flag)
        {
            flag = false;
            for (int i = limInicio; i < limFim; i++)
            {
                Registro regI = leRegistro(i);
                Registro regI1 = leRegistro(i + 1);
                comp++;
                if (regI.getNumero() > regI1.getNumero())
                {
                    gravaRegistro(i, regI1);
                    gravaRegistro(i + 1, regI);
                    mov += 2;
                    flag = true;
                }
            }
            limFim--;
            if (!flag)
                break;
            for (int i = limFim; i > limInicio; i--)
            {
                Registro regI = leRegistro(i);
                Registro regI1 = leRegistro(i - 1);
                comp++;
                if (regI.getNumero() < regI1.getNumero())
                {
                    gravaRegistro(i, regI1);
                    gravaRegistro(i - 1, regI);
                    mov += 2;
                    flag = true;
                }
            }
            limInicio++;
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
        int n = filesize();
        int dist = distancia(n);
        while (dist > 0)
        {
            for (int i = dist; i < n; i++)
            {
                Registro aux = leRegistro(i);
                mov++;
                int pos = i;
                Registro regDist = leRegistro(pos - dist);
                comp++;
                while (pos >= dist && regDist.getNumero() > aux.getNumero())
                {
                    gravaRegistro(pos, regDist);
                    mov++;
                    pos = pos - dist;
                    if (pos >= dist)
                    {
                        regDist = leRegistro(pos - dist);
                        comp++;
                    }
                }
                gravaRegistro(pos, aux);
                mov++;
            }
            dist = dist / 3;
        }
    }

    public void heap()
    {
        int n = filesize(), tl2 = n, pai, f1, f2, maiorF;
        while (tl2 > 1)
        {
            for (pai = tl2 / 2 - 1; pai >= 0; pai--)
            {
                f1 = 2 * pai + 1;
                f2 = f1 + 1;
                maiorF = f1;
                if (f2 < tl2)
                {
                    Registro regF1 = leRegistro(f1);
                    Registro regF2 = leRegistro(f2);
                    comp++;
                    if (regF2.getNumero() > regF1.getNumero())
                        maiorF = f2;
                }
                Registro regMaior = leRegistro(maiorF);
                Registro regPai = leRegistro(pai);
                comp++;
                if (regMaior.getNumero() > regPai.getNumero())
                {
                    gravaRegistro(maiorF, regPai);
                    gravaRegistro(pai, regMaior);
                    mov += 2;
                }
            }
            tl2--;
            Registro reg0 = leRegistro(0);
            Registro regTl2 = leRegistro(tl2);
            gravaRegistro(0, regTl2);
            gravaRegistro(tl2, reg0);
            mov += 2;
        }
    }

    public void quickSemPivo()
    {
        quickRecSemPivo(0, filesize() - 1);
    }

    private void quickRecSemPivo(int esq, int dir)
    {
        if (esq >= dir)
            return;
        Registro pivo = leRegistro(esq);
        int i = esq + 1, j = dir;
        while (i <= j)
        {
            Registro regI = leRegistro(i);
            comp++;
            while (i <= dir && regI.getNumero() <= pivo.getNumero())
            {
                i++;
                if (i <= dir)
                {
                    regI = leRegistro(i);
                    comp++;
                }
            }
            Registro regJ = leRegistro(j);
            comp++;
            while (j > esq && regJ.getNumero() > pivo.getNumero())
            {
                j--;
                if (j > esq)
                {
                    regJ = leRegistro(j);
                    comp++;
                }
            }
            if (i < j)
            {
                regI = leRegistro(i);
                regJ = leRegistro(j);
                gravaRegistro(i, regJ);
                gravaRegistro(j, regI);
                mov += 2;
            }
        }
        Registro regJ = leRegistro(j);
        comp++;
        if (pivo.getNumero() > regJ.getNumero())
        {
            gravaRegistro(esq, regJ);
            gravaRegistro(j, pivo);
            mov += 2;
        }
        quickRecSemPivo(esq, j - 1);
        quickRecSemPivo(j + 1, dir);
    }

    public void quickComPivo()
    {
        quickRecComPivo(0, filesize() - 1);
    }

    private void quickRecComPivo(int esq, int dir)
    {
        if (esq >= dir)
            return;
        int meio = (esq + dir) / 2;
        Registro regEsq = leRegistro(esq);
        Registro regMeio = leRegistro(meio);
        Registro regDir = leRegistro(dir);
        comp += 3;
        if (regMeio.getNumero() < regEsq.getNumero())
        {
            gravaRegistro(esq, regMeio);
            gravaRegistro(meio, regEsq);
            mov += 2;
            regEsq = leRegistro(esq);
            regMeio = leRegistro(meio);
        }
        if (regDir.getNumero() < regEsq.getNumero())
        {
            gravaRegistro(esq, regDir);
            gravaRegistro(dir, regEsq);
            mov += 2;
            regEsq = leRegistro(esq);
            regDir = leRegistro(dir);
        }
        if (regDir.getNumero() < regMeio.getNumero())
        {
            gravaRegistro(meio, regDir);
            gravaRegistro(dir, regMeio);
            mov += 2;
            regMeio = leRegistro(meio);
        }
        gravaRegistro(esq, regMeio);
        gravaRegistro(meio, regEsq);
        mov += 2;

        Registro pivo = leRegistro(esq);
        int i = esq + 1, j = dir;
        while (i <= j)
        {
            Registro regI = leRegistro(i);
            comp++;
            while (i <= dir && regI.getNumero() <= pivo.getNumero())
            {
                i++;
                if (i <= dir)
                {
                    regI = leRegistro(i);
                    comp++;
                }
            }
            Registro regJ = leRegistro(j);
            comp++;
            while (j > esq && regJ.getNumero() > pivo.getNumero())
            {
                j--;
                if (j > esq)
                {
                    regJ = leRegistro(j);
                    comp++;
                }
            }
            if (i < j)
            {
                regI = leRegistro(i);
                regJ = leRegistro(j);
                gravaRegistro(i, regJ);
                gravaRegistro(j, regI);
                mov += 2;
            }
        }
        Registro regJ = leRegistro(j);
        comp++;
        if (pivo.getNumero() > regJ.getNumero())
        {
            gravaRegistro(esq, regJ);
            gravaRegistro(j, pivo);
            mov += 2;
        }
        quickRecComPivo(esq, j - 1);
        quickRecComPivo(j + 1, dir);
    }

    public void merge()
    {
        int n = filesize();
        int seq = 1;
        while (seq < n)
        {
            int pos = 0;
            while (pos < n)
            {
                int ini1 = pos, fim1 = pos + seq - 1;
                int ini2 = pos + seq, fim2 = pos + 2 * seq - 1;
                if (ini2 >= n)
                    break;
                if (fim2 >= n)
                    fim2 = n - 1;
                int tam = fim2 - ini1 + 1;
                Registro temp[] = new Registro[tam];
                int i = ini1, j = ini2, k = 0;
                while (i <= fim1 && j <= fim2)
                {
                    Registro regI = leRegistro(i);
                    Registro regJ = leRegistro(j);
                    comp++;
                    if (regI.getNumero() <= regJ.getNumero())
                    {
                        temp[k++] = regI;
                        mov++;
                        i++;
                    }
                    else
                    {
                        temp[k++] = regJ;
                        mov++;
                        j++;
                    }
                }
                while (i <= fim1)
                {
                    temp[k++] = leRegistro(i);
                    mov++;
                    i++;
                }
                while (j <= fim2)
                {
                    temp[k++] = leRegistro(j);
                    mov++;
                    j++;
                }
                for (int v = 0; v < k; v++)
                {
                    gravaRegistro(ini1 + v, temp[v]);
                    mov++;
                }
                pos = pos + 2 * seq;
            }
            seq = seq * 2;
        }
    }

    public void mergeSort() //SEGUNDA IMPLEMENTACAO
    {
        mergeMelhor(0, filesize() - 1);
    }

    private void mergeMelhor(int esq, int dir)
    {
        if (esq < dir)
        {
            int meio = (esq + dir) / 2;
            mergeMelhor(esq, meio);
            mergeMelhor(meio + 1, dir);
            fusaoMerge(esq, meio, meio + 1, dir);
        }
    }

    private void fusaoMerge(int ini1, int fim1, int ini2, int fim2)
    {
        int tam = fim2 - ini1 + 1;
        Registro aux[] = new Registro[tam];
        int i = ini1, j = ini2, k = 0;
        while (i <= fim1 && j <= fim2)
        {
            Registro regI = leRegistro(i);
            Registro regJ = leRegistro(j);
            comp++;
            if (regI.getNumero() <= regJ.getNumero())
            {
                aux[k++] = regI;
                mov++;
                i++;
            }
            else
            {
                aux[k++] = regJ;
                mov++;
                j++;
            }
        }
        while (i <= fim1)
        {
            aux[k++] = leRegistro(i);
            mov++;
            i++;
        }
        while (j <= fim2)
        {
            aux[k++] = leRegistro(j);
            mov++;
            j++;
        }
        for (int v = 0; v < k; v++)
        {
            gravaRegistro(ini1 + v, aux[v]);
            mov++;
        }
    }

    public void counting()
    {
        int n = filesize();
        Registro reg0 = leRegistro(0);
        int min = reg0.getNumero(), max = reg0.getNumero();
        for (int i = 1; i < n; i++)
        {
            Registro reg = leRegistro(i);
            comp += 2;
            if (reg.getNumero() < min)
                min = reg.getNumero();
            if (reg.getNumero() > max)
                max = reg.getNumero();
        }
        int range = max - min + 1;
        int count[] = new int[range];
        for (int i = 0; i < n; i++)
        {
            Registro reg = leRegistro(i);
            count[reg.getNumero() - min]++;
        }
        int pos = 0;
        for (int i = 0; i < range; i++)
        {
            while (count[i] > 0)
            {
                Registro reg = new Registro(i + min);
                gravaRegistro(pos, reg);
                mov++;
                pos++;
                count[i]--;
            }
        }
    }

    public void bucket()
    {
        int n = filesize();
        Registro reg0 = leRegistro(0);
        int min = reg0.getNumero(), max = reg0.getNumero();
        for (int i = 1; i < n; i++)
        {
            Registro reg = leRegistro(i);
            comp += 2;
            if (reg.getNumero() < min)
                min = reg.getNumero();
            if (reg.getNumero() > max)
                max = reg.getNumero();
        }
        int numBaldes = n;
        int baldes[][] = new int[numBaldes][n];
        int tamBaldes[] = new int[numBaldes];
        for (int i = 0; i < n; i++)
        {
            Registro reg = leRegistro(i);
            int idx = (int) ((long)(reg.getNumero() - min) * (numBaldes - 1) / (max - min == 0 ? 1 : max - min));
            baldes[idx][tamBaldes[idx]++] = reg.getNumero();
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
                    comp++;
                    mov++;
                }
                if (k >= 0)
                    comp++;
                baldes[i][k + 1] = aux;
                mov++;
            }
        }
        int pos = 0;
        for (int i = 0; i < numBaldes; i++)
        {
            for (int j = 0; j < tamBaldes[i]; j++)
            {
                Registro reg = new Registro(baldes[i][j]);
                gravaRegistro(pos, reg);
                mov++;
                pos++;
            }
        }
    }

    public void radix()
    {
        int n = filesize();
        Registro reg0 = leRegistro(0);
        int min = reg0.getNumero(), max = reg0.getNumero();
        for (int i = 1; i < n; i++)
        {
            Registro reg = leRegistro(i);
            if (reg.getNumero() < min)
                min = reg.getNumero();
            if (reg.getNumero() > max)
                max = reg.getNumero();
        }
        int exp = 1;
        while ((max - min) / exp > 0) //desconta o menor para funcionar com negativos
        {
            int count[] = new int[10];
            int saida[] = new int[n];
            for (int i = 0; i < n; i++)
            {
                Registro reg = leRegistro(i);
                count[((reg.getNumero() - min) / exp) % 10]++;
            }
            for (int i = 1; i < 10; i++)
                count[i] += count[i - 1];
            for (int i = n - 1; i >= 0; i--)
            {
                Registro reg = leRegistro(i);
                saida[count[((reg.getNumero() - min) / exp) % 10] - 1] = reg.getNumero();
                count[((reg.getNumero() - min) / exp) % 10]--;
                mov++;
            }
            for (int i = 0; i < n; i++)
            {
                Registro reg = new Registro(saida[i]);
                gravaRegistro(i, reg);
                mov++;
            }
            exp = exp * 10;
        }
    }

    public void comb()
    {
        int n = filesize();
        int gap = n;
        boolean flag = true;
        while (gap > 1 || flag)
        {
            gap = (int) (gap / 1.3);
            if (gap < 1)
                gap = 1;
            flag = false;
            for (int i = 0; i + gap < n; i++)
            {
                Registro regI = leRegistro(i);
                Registro regG = leRegistro(i + gap);
                comp++;
                if (regI.getNumero() > regG.getNumero())
                {
                    gravaRegistro(i, regG);
                    gravaRegistro(i + gap, regI);
                    mov += 2;
                    flag = true;
                }
            }
        }
    }

    public void gnome()
    {
        int n = filesize();
        int i = 1;
        while (i < n)
        {
            Registro regI = leRegistro(i);
            Registro regI1 = leRegistro(i - 1);
            comp++;
            if (i == 0 || regI.getNumero() >= regI1.getNumero())
            {
                i++;
            }
            else
            {
                gravaRegistro(i, regI1);
                gravaRegistro(i - 1, regI);
                mov += 2;
                i--;
                if (i == 0)
                    i = 1;
            }
        }
    }

    public void tim()
    {
        int n = filesize();
        int minRun = 32;
        if (n < minRun)
            minRun = n;
        for (int i = 0; i < n; i += minRun)
        {
            int fimRun = i + minRun - 1;
            if (fimRun >= n)
                fimRun = n - 1;
            for (int j = i + 1; j <= fimRun; j++)
            {
                Registro aux = leRegistro(j);
                mov++;
                int pos = j;
                while (pos > i)
                {
                    Registro regAnt = leRegistro(pos - 1);
                    comp++;
                    if (regAnt.getNumero() > aux.getNumero())
                    {
                        gravaRegistro(pos, regAnt);
                        mov++;
                        pos--;
                    }
                    else
                        break;
                }
                gravaRegistro(pos, aux);
                mov++;
            }
        }
        int tamanho = minRun;
        while (tamanho < n)
        {
            for (int i = 0; i < n; i += 2 * tamanho)
            {
                int ini1 = i, fim1 = i + tamanho - 1;
                int ini2 = i + tamanho, fim2 = i + 2 * tamanho - 1;
                if (ini2 >= n)
                    break;
                if (fim2 >= n)
                    fim2 = n - 1;
                fusaoMerge(ini1, fim1, ini2, fim2);
            }
            tamanho = tamanho * 2;
        }
    }

    public void exibirArq()
    {
        seekArq(0);
        int n = filesize();
        for (int i = 0; i < n; i++)
        {
            Registro reg = new Registro();
            reg.leDoArq(arquivo);
            System.out.println("Pos " + i + " - Numero: " + reg.getNumero());
        }
    }
}

public class ordenacao_arquivo
{
    Arquivo arqOrd, arqRev, arqRand, auxOrd, auxRev, auxRand;
    String caminho;

    public ordenacao_arquivo()
    {
        caminho = "src/";
        arqOrd = new Arquivo(caminho + "arquivoOrd.dat");
        arqRev = new Arquivo(caminho + "arquivoRev.dat");
        arqRand = new Arquivo(caminho + "arquivoRand.dat");
        auxOrd = new Arquivo(caminho + "auxOrd.dat");
        auxRev = new Arquivo(caminho + "auxRev.dat");
        auxRand = new Arquivo(caminho + "auxRand.dat");
    }

    //equacoes de complexidade
    //Insercao Direta
    int calculaCompInsDir(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return n - 1;
        if (tipo.equals("rev"))
            return n * (n - 1) / 2;
        return (n * n - n) / 4;
    }

    int calculaMovInsDir(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return 2 * (n - 1);
        if (tipo.equals("rev"))
            return (n * n - n) / 2 + 2 * (n - 1);
        return (n * n - n) / 4 + 2 * (n - 1);
    }

    //Insercao Binaria
    int calculaCompInsBin(int n, String tipo)
    {
        int soma = 0;
        for (int i = 1; i < n; i++)
            soma += (int) (Math.log(i + 1) / Math.log(2));
        return soma;
    }

    int calculaMovInsBin(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return 2 * (n - 1);
        if (tipo.equals("rev"))
            return (n * n - n) / 2 + 2 * (n - 1);
        return (n * n - n) / 4 + 2 * (n - 1);
    }

    //Selecao Direta
    int calculaCompSelecao(int n, String tipo)
    {
        return n * (n - 1) / 2;
    }

    int calculaMovSelecao(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return 0;
        if (tipo.equals("rev"))
            return 2 * (n / 2);
        return 2 * (n - 1);
    }

    //Bolha
    int calculaCompBolha(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return n - 1;
        if (tipo.equals("rev"))
            return n * (n - 1) / 2;
        return n * (n - 1) / 4;
    }

    int calculaMovBolha(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return 0;
        if (tipo.equals("rev"))
            return n * (n - 1);
        return n * (n - 1) / 2;
    }

    //Shake
    int calculaCompShake(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return n - 1;
        if (tipo.equals("rev"))
            return n * (n - 1) / 2;
        return n * (n - 1) / 4;
    }

    int calculaMovShake(int n, String tipo)
    {
        if (tipo.equals("ord"))
            return 0;
        if (tipo.equals("rev"))
            return n * (n - 1);
        return n * (n - 1) / 2;
    }

    private void executaMetodo(Arquivo arq, String metodo)
    {
        if (metodo.equals("insercaoDireta")) arq.insercaoDireta();
        else if (metodo.equals("insercaoBinaria")) arq.insercaoBinaria();
        else if (metodo.equals("selecaoDireta")) arq.selecaoDireta();
        else if (metodo.equals("bolha")) arq.bolha();
        else if (metodo.equals("shake")) arq.shake();
        else if (metodo.equals("shell")) arq.shell();
        else if (metodo.equals("heap")) arq.heap();
        else if (metodo.equals("quickSemPivo")) arq.quickSemPivo();
        else if (metodo.equals("quickComPivo")) arq.quickComPivo();
        else if (metodo.equals("merge")) arq.merge();
        else if (metodo.equals("mergeSort")) arq.mergeSort();
        else if (metodo.equals("counting")) arq.counting();
        else if (metodo.equals("bucket")) arq.bucket();
        else if (metodo.equals("radix")) arq.radix();
        else if (metodo.equals("comb")) arq.comb();
        else if (metodo.equals("gnome")) arq.gnome();
        else if (metodo.equals("tim")) arq.tim();
    }

    private String calculaCompEqua(String metodo, int n, String tipo)
    {
        if (metodo.equals("insercaoDireta")) return "" + calculaCompInsDir(n, tipo);
        if (metodo.equals("insercaoBinaria")) return "" + calculaCompInsBin(n, tipo);
        if (metodo.equals("selecaoDireta")) return "" + calculaCompSelecao(n, tipo);
        if (metodo.equals("bolha")) return "" + calculaCompBolha(n, tipo);
        if (metodo.equals("shake")) return "" + calculaCompShake(n, tipo);
        return "-";
    }

    private String calculaMovEqua(String metodo, int n, String tipo)
    {
        if (metodo.equals("insercaoDireta")) return "" + calculaMovInsDir(n, tipo);
        if (metodo.equals("insercaoBinaria")) return "" + calculaMovInsBin(n, tipo);
        if (metodo.equals("selecaoDireta")) return "" + calculaMovSelecao(n, tipo);
        if (metodo.equals("bolha")) return "" + calculaMovBolha(n, tipo);
        if (metodo.equals("shake")) return "" + calculaMovShake(n, tipo);
        return "-";
    }

    public void geraTabela()
    {
        arqOrd.geraArquivoOrdenado();
        arqRev.geraArquivoReverso();
        arqRand.geraArquivoRandomico();
        int n = arqOrd.filesize();

        String metodos[] = {"insercaoDireta", "insercaoBinaria", "selecaoDireta",
                "bolha", "shake", "shell", "heap", "quickSemPivo", "quickComPivo",
                "merge", "mergeSort", "counting", "bucket", "radix", "comb", "gnome", "tim"};
        String nomes[] = {"Insercao Direta", "Insercao Binaria", "Selecao Direta",
                "Bolha", "Shake", "Shell", "Heap", "Quick s/ pivo", "Quick c/ pivo",
                "Merge 1a Implement", "Merge 2a Implement", "Counting", "Bucket",
                "Radix", "Comb", "Gnome", "Tim"};

        try
        {
            PrintWriter pw = new PrintWriter(new FileWriter(caminho + "resultado.txt"));
            pw.printf("%-22s", "Metodo");
            pw.printf("| %-12s %-12s %-12s %-12s %-12s", "Comp.P", "Comp.E", "Mov.P", "Mov.E", "Tempo(s)");
            pw.printf("| %-12s %-12s %-12s %-12s %-12s", "Comp.P", "Comp.E", "Mov.P", "Mov.E", "Tempo(s)");
            pw.printf("| %-12s %-12s %-12s %-12s %-12s", "Comp.P", "Comp.E", "Mov.P", "Mov.E", "Tempo(s)");
            pw.println();
            pw.printf("%-22s", "");
            pw.printf("| %-62s", "Arquivo Ordenado");
            pw.printf("| %-62s", "Arquivo em Ordem Reversa");
            pw.printf("| %-62s", "Arquivo Randomico");
            pw.println();
            pw.println("----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");

            for (int m = 0; m < metodos.length; m++)
            {
                System.out.println("Executando: " + nomes[m] + "...");
                int compO, movO, compRev, movRev, compRand, movRand;
                long tini, tfim, ttotalO, ttotalRev, ttotalRand;

                //Arquivo Ordenado
                auxOrd.copiaArquivo(arqOrd.getFile());
                auxOrd.initComp();
                auxOrd.initMov();
                tini = System.currentTimeMillis();
                executaMetodo(auxOrd, metodos[m]);
                tfim = System.currentTimeMillis();
                compO = auxOrd.getComp();
                movO = auxOrd.getMov();
                ttotalO = tfim - tini;

                //Arquivo Reverso
                auxRev.copiaArquivo(arqRev.getFile());
                auxRev.initComp();
                auxRev.initMov();
                tini = System.currentTimeMillis();
                executaMetodo(auxRev, metodos[m]);
                tfim = System.currentTimeMillis();
                compRev = auxRev.getComp();
                movRev = auxRev.getMov();
                ttotalRev = tfim - tini;

                //Arquivo Randomico
                auxRand.copiaArquivo(arqRand.getFile());
                auxRand.initComp();
                auxRand.initMov();
                tini = System.currentTimeMillis();
                executaMetodo(auxRand, metodos[m]);
                tfim = System.currentTimeMillis();
                compRand = auxRand.getComp();
                movRand = auxRand.getMov();
                ttotalRand = tfim - tini;

                String compEqO = calculaCompEqua(metodos[m], n, "ord");
                String movEqO = calculaMovEqua(metodos[m], n, "ord");
                String compEqRev = calculaCompEqua(metodos[m], n, "rev");
                String movEqRev = calculaMovEqua(metodos[m], n, "rev");
                String compEqRand = calculaCompEqua(metodos[m], n, "rand");
                String movEqRand = calculaMovEqua(metodos[m], n, "rand");

                double tempoO = ttotalO / 1000.0;
                double tempoRev = ttotalRev / 1000.0;
                double tempoRand = ttotalRand / 1000.0;

                pw.printf("%-22s", nomes[m]);
                pw.printf("| %-12d %-12s %-12d %-12s %-12.3f", compO, compEqO, movO, movEqO, tempoO);
                pw.printf("| %-12d %-12s %-12d %-12s %-12.3f", compRev, compEqRev, movRev, movEqRev, tempoRev);
                pw.printf("| %-12d %-12s %-12d %-12s %-12.3f", compRand, compEqRand, movRand, movEqRand, tempoRand);
                pw.println();
            }
            pw.close();
            System.out.println("Tabela gravada em " + caminho + "resultado.txt");
        } catch (IOException e)
        {
            System.out.println("Erro ao gravar tabela: " + e.getMessage());
        }
    }

    public static void main(String args[])
    {
        ordenacao_arquivo p = new ordenacao_arquivo();
        p.geraTabela();
    }
}
