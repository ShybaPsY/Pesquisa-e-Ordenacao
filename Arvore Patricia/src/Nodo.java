public class Nodo
{
    public char[] letras;
    public int numero;
    public Nodo[] ponteiros;
    public int qtd;
    public String palavra;

    public Nodo()
    {
        letras = new char[26];
        ponteiros = new Nodo[26];
        qtd = 0;
        numero = 0;
        palavra = null;
    }

    public int ramoDe(char letra)
    {
        int pos = -1;
        for(int i = 0; i < qtd && pos == -1; i++)
            if(letras[i] == letra)
                pos = i;
        return pos;
    }

    public void addRamo(char letra, Nodo filho)
    {
        int i = qtd - 1;
        while(i >= 0 && letras[i] > letra)
        {
            letras[i+1] = letras[i];
            ponteiros[i+1] = ponteiros[i];
            i--;
        }
        letras[i+1] = letra;
        ponteiros[i+1] = filho;
        qtd++;
    }

    public boolean ehFolha()
    {
        return qtd == 0;
    }
}
