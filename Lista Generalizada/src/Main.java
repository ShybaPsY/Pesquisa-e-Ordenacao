public class Main {
    public static void main(String[] args) {
        ListaGen lista = new ListaGen();
        lista.construir("[aaa, [bbb, ccc], ddd, [eee , [   ], fff]]");
        System.out.println(lista.toString());
    }
}
