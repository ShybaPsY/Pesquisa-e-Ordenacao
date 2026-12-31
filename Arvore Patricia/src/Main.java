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
        ArvorePatricia arv = new ArvorePatricia();

        String[] palavras = {
            "galo", "gel", "sol", "sola", "solo", "solar",
            "sal", "sala", "sino", "gato", "gata", "casa",
            "caso", "carro", "cama", "cabo", "bola", "bolo",
            "bota", "boi", "pato", "pata", "pular", "porta",
            "porto", "mala", "mar", "mesa", "mel", "lua",
            "luar", "livro", "lima", "rato", "rosa", "rua"
        };

        for(int i = 0; i < palavras.length; i++)
            arv.inserir(palavras[i]);

        System.out.println("===== b) TODAS AS PALAVRAS DA ARVORE (percurso iterativo) =====");
        arv.exibirPalavras();

        System.out.println("\n===== c) BUSCA DE PALAVRAS =====");
        String[] buscas = { "sol", "sola", "solar", "gato", "gel", "rua", "sapo", "so", "solare", "casaco" };
        for(int i = 0; i < buscas.length; i++)
            System.out.println("buscar(\"" + buscas[i] + "\") = " + arv.buscar(buscas[i]));

        System.out.println("\n===== d) NOS DA ARVORE NIVEL A NIVEL =====");
        arv.exibirNiveis();
    }
}
