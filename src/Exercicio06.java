/*
Exercício 06 - alterando posição
Crie um array {10, 20, 30}. Altere a segunda posição para 99 e exiba o array com for-each.
*/

public class Exercicio06 {
    public static void main(String[] args) {
        int[] numeros = {10, 20, 30};
        numeros[1] = 99;

        for (int numero : numeros) {
            System.out.println(numero);
        }
    }
}
