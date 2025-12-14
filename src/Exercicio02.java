import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();

        int number = 0;

        while ( x != 0){
            number += x;
            x = sc.nextInt();
        }
        System.out.println(number);
        sc.close();
    }
}
