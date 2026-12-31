/**
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * ~   ______        __           _        __   __  ___                  __                __                            ~
 * ~  / ____/____ _ / /_   _____ (_)___   / /  /  |/  /___   ____   ____/ /___   _____    / /   ____   ____   ___   _____~
 * ~ / / __ / __ `// __ \ / ___// // _ \ / /  / /|_/ // _ \ / __ \ / __  // _ \ / ___/   / /   / __ \ / __ \ / _ \ / ___/~
 * ~/ /_/ // /_/ // /_/ // /   / //  __// /  / /  / //  __// / / // /_/ //  __/(__  )   / /___/ /_/ // /_/ //  __/(__  ) ~
 * ~\____/ \__,_//_.___//_/   /_/ \___//_/  /_/  /_/ \___//_/ /_/ \__,_/ \___//____/   /_____/\____// .___/ \___//____/  ~
 * ~                                                                                               /_/                   ~
 * ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
 * https://www.asciiart.eu/text-to-ascii-art
 */


public class Main
{
    public static void main(String[] args)
    {
        No.n = 4;
        ArvoreBMais arvore = new ArvoreBMais();
        for(int i = 1; i <= 300; i++)
            arvore.inserir(i, i);

        System.out.println("===== ARVORE B+ (n = 4) - 300 insercoes (1..300) =====");
        System.out.print("a) Folhas encadeadas: ");
        arvore.exibirFolhas();
        System.out.print("b) In-ordem.........: ");
        arvore.in_ordem();

        for(int i = 50; i <= 250; i++)
            arvore.excluir(i);

        System.out.println("\n--- Apos excluir as chaves de 50 a 250 ---");
        System.out.print("a) Folhas encadeadas: ");
        arvore.exibirFolhas();
        System.out.print("b) In-ordem.........: ");
        arvore.in_ordem();

        No.n = 5;
        arvore = new ArvoreBMais();
        for(int i = 1; i <= 400; i++)
            arvore.inserir(i * 2, i * 2);

        System.out.println("\n\n===== ARVORE B+ (n = 5) - 400 insercoes (pares 2..800) =====");
        System.out.print("a) Folhas encadeadas: ");
        arvore.exibirFolhas();
        System.out.print("b) In-ordem.........: ");
        arvore.in_ordem();

        for(int i = 1; i <= 200; i++)
            arvore.excluir(i * 2);

        System.out.println("\n--- Apos excluir 200 valores (pares 2..400) ---");
        System.out.print("a) Folhas encadeadas: ");
        arvore.exibirFolhas();
        System.out.print("b) In-ordem.........: ");
        arvore.in_ordem();
    }
}
