
public class Main
{
    public static void main(String[] args)
    {
        int dados[] = {38, 27, 43, 3, 9, 82, 10, 1, 45, 17, 5, 64};

        String metodos[] = {"insercaoDireta", "insercaoBinaria", "selecaoDireta",
                "bolha", "shake", "shell", "heap", "quickSemPivo", "quickComPivo",
                "merge", "mergeSort", "counting", "bucket", "radix", "comb", "gnome", "tim"};

        for (int m = 0; m < metodos.length; m++)
        {
            ordenacao ord = new ordenacao();
            for (int i = 0; i < dados.length; i++)
                ord.inserirNoFinal(dados[i]);

            System.out.print(metodos[m] + ": ");

            if (metodos[m].equals("insercaoDireta")) ord.insercaoDireta();
            else if (metodos[m].equals("insercaoBinaria")) ord.insercaoBinaria();
            else if (metodos[m].equals("selecaoDireta")) ord.selecaoDireta();
            else if (metodos[m].equals("bolha")) ord.bolha();
            else if (metodos[m].equals("shake")) ord.shake();
            else if (metodos[m].equals("shell")) ord.shell();
            else if (metodos[m].equals("heap")) ord.heap();
            else if (metodos[m].equals("quickSemPivo")) ord.quickSemPivo();
            else if (metodos[m].equals("quickComPivo")) ord.quickComPivo();
            else if (metodos[m].equals("merge")) ord.merge();
            else if (metodos[m].equals("mergeSort")) ord.mergeSort();
            else if (metodos[m].equals("counting")) ord.counting();
            else if (metodos[m].equals("bucket")) ord.bucket();
            else if (metodos[m].equals("radix")) ord.radix();
            else if (metodos[m].equals("comb")) ord.comb();
            else if (metodos[m].equals("gnome")) ord.gnome();
            else if (metodos[m].equals("tim")) ord.tim();

            ord.exibir();
        }
    }
}
