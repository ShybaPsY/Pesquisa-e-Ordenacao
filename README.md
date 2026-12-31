# Pesquisa e Ordenação

Trabalhos da matéria de Pesquisa e Ordenação, em Java, sem usar as estruturas prontas da linguagem.

| Pasta | Conteúdo |
|---|---|
| `Metodos de ordenacao` | 17 métodos em lista duplamente encadeada e em arquivo binário, com tabela de comparações, movimentações e tempo |
| `Animacao` | animação em JavaFX do Shell Sort e do Heap Sort, com o código sendo marcado linha a linha |
| `Ordenacao em vetor` | bolha, heap, shell e merge em vetor |
| `Arvore B+` | inserção e exclusão com divisão, redistribuição e concatenação, folhas encadeadas |
| `Arvore Patricia` | inserção, busca, percurso iterativo e exibição nível a nível |
| `Lista Generalizada` | monta a lista a partir de uma string e volta para string |
| `Lista de Listas` | estados e cidades: inserir, ordenar, buscar e listar |

Os métodos de ordenação são inserção direta e binária, seleção direta, bolha, shake, shell, heap, quick com e sem pivô, duas versões do merge, counting, bucket, radix, comb, gnome e tim.

## Como rodar

Cada pasta é um projeto. Pela IDE é só abrir e rodar a classe `Main`. Pelo terminal, dentro da pasta:

```
javac -d out src/*.java
java -cp out Main
```

Em `Metodos de ordenacao`, a tabela dos arquivos sai com `java -cp out ordenacao_arquivo`. Ela usa 1024 registros de 2 KB em três ordens diferentes, então demora. Um resultado pronto está em `src/resultado.txt`.

A animação usa Maven: `./mvnw javafx:run` (precisa do Java 21).
