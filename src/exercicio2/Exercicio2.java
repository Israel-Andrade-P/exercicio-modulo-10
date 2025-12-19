package exercicio2;

import java.util.Arrays;
import java.util.Scanner;

public class Exercicio2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int[] myArray = getArray(sc);
        System.out.println("----ANTES----");
        Arrays.stream(myArray).forEach(System.out::println);

        alterArray(myArray);
        System.out.println("----DEPOIS----");
        Arrays.stream(myArray).forEach(System.out::println);
    }

    public static int[] getArray(Scanner sc) {
        System.out.print("Qual o tamanho do array? ");
        int size = sc.nextInt();
        int[] userArray = new int[size];
        for(int i = 0; i < userArray.length; i++) {
            System.out.printf("Insira um valor na posição: %d\n", i);
            userArray[i] = sc.nextInt();
        }
        return userArray;
    }

    public static void alterArray(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] % 2 == 0) {
                nums[i] *= 2;
            }else {
                nums[i] = (int) Math.pow(nums[i], 2);
            }
        }
    }
}
