public class Main {
    public static void main(String[] args) {
        ListaEstados lista = new ListaEstados();

        // a) Inserir pares Estado, Cidade ao final (tipo Fila)
        lista.inserir("Parana", "Apucarana");
        lista.inserir("Parana", "Arapongas");
        lista.inserir("Parana", "Maringa");
        lista.inserir("Parana", "Londrina");
        lista.inserir("Santa Catarina", "Blumenau");
        lista.inserir("Santa Catarina", "Joinville");
        lista.inserir("Sao Paulo", "Assis");
        lista.inserir("Sao Paulo", "Marilia");
        lista.inserir("Sao Paulo", "Pres. Prudente");

        System.out.println("=== LISTA ANTES DE ORDENAR ===");
        lista.listarTudo();

        // b) Ordenar
        lista.ordenar();
        System.out.println("=== LISTA APOS ORDENAR ===");
        lista.listarTudo();

        // c) Buscar Estado
        System.out.println("=== BUSCAR ESTADO ===");
        NodoEstado encontrado = lista.buscar("Parana");
        if (encontrado != null) {
            System.out.println("Estado encontrado: " + encontrado.getNome());
        } else {
            System.out.println("Estado nao encontrado.");
        }

        NodoEstado naoEncontrado = lista.buscar("Minas Gerais");
        if (naoEncontrado != null) {
            System.out.println("Estado encontrado: " + naoEncontrado.getNome());
        } else {
            System.out.println("Estado 'Minas Gerais' nao encontrado.");
        }
        System.out.println();

        // d) Listar cidades de um estado
        System.out.println("=== LISTAR CIDADES DE UM ESTADO ===");
        lista.listarCidades("Sao Paulo");
        System.out.println();

        // e) Verificar par Estado, Cidade
        System.out.println("=== VERIFICAR PAR ESTADO, CIDADE ===");
        System.out.println("Parana, Maringa: " + lista.verificar("Parana", "Maringa"));
        System.out.println("Sao Paulo, Campinas: " + lista.verificar("Sao Paulo", "Campinas"));
    }
}
