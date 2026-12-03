/*
Exercício 09 - for-each
Crie um array de quatro produtos e exiba cada nome usando for-each.
*/

public class Exercicio09 {
    public static void main(String[] args) {
        String[] produtos = {"Notebook", "Mouse", "Teclado", "Monitor"};

        for (String produto : produtos) {
            System.out.println(produto);
        }
    }
}
