import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt(); // LÊ O NÚMERO DIGITADO PELO USUÁRIO
                              // ESSE NÚMERO SERÁ USADO PARA ENTRAR NO WHILE

        int contador = 0; // VARIÁVEL QUE VAI CONTAR QUANTOS NÚMEROS FORAM DIGITADOS

        while ( x != 0 ){ // ENQUANTO O NÚMERO DIGITADO FOR DIFERENTE DE ZERO,
                          // O PROGRAMA CONTINUA REPETINDO.

            contador += 1; // SOMA 1 AO CONTADOR. SIGNIFICA: "FOI DIGITADO MAIS UM NÚMERO"

            x = sc.nextInt(); // LÊ O PRÓXIMO NÚMERO DIGITADO PELO USUÁRIO
                              // ESSE VALOR SERÁ TESTADO NOVAMENTE NO WHILE
        }
        System.out.println(contador);
        sc.close();
    }
}
