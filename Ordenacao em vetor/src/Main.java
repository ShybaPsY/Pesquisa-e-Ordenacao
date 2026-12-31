public class Main {
    public static void main(String[] args) {
        int dados[] = {38, 27, 43, 3, 9, 82, 10, 1, 45, 17, 5, 64, 12, 71, 30, 8};
        String metodos[] = {"bolha", "heap", "shell", "merge", "mergeSort"};

        for (int m = 0; m < metodos.length; m++) {
            ordenacao ord = new ordenacao(dados.clone());
            if(metodos[m].equals("bolha")) ord.bolha();
            else if(metodos[m].equals("heap")) ord.heap();
            else if(metodos[m].equals("shell")) ord.shell();
            else if(metodos[m].equals("merge")) ord.merge();
            else if(metodos[m].equals("mergeSort")) ord.mergeSort();
            System.out.print(metodos[m] + ": ");
            ord.exibir();
        }
    }
}
