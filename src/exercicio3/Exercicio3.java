package exercicio3;

import java.util.Scanner;

public class Exercicio3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Passe a palavra que deseja inverter");
        char[] palavra = sc.nextLine().toCharArray();
        reverseArray(palavra);
        for(char c : palavra) {
            System.out.printf("%c", c);
        }
    }

    private static void reverseArray(char[] letters) {
        int i = 0, j = letters.length - 1;
        while(i < j) {
            char temp = letters[i];
            letters[i] = letters[j];
            letters[j] = temp;
            i++;
            j--;
        }
    }
}
