package exercicio1;

import java.util.Arrays;
import java.util.Random;

public class Exercicio1 {
    static void main() {
        int[] myArray = getArray(6);
        System.out.println("----VETOR FORA DE ORDEM----");
        Arrays.stream(myArray).forEach(num -> System.out.printf("%d ", num));

        System.out.println();

        bubbleSort(myArray);
        System.out.println("----VETOR EM ORDERM----");
        Arrays.stream(myArray).forEach(num -> System.out.printf("%d ", num));
    }

    public static int[] getArray(int size) {
        Random rand = new Random();
        int[] nums = new int[size];
        for (int i = 0; i < nums.length; i++) {
            nums[i] = rand.nextInt(1, 100);
        }
        return nums;
    }

    public static void bubbleSort(int[] nums) {
        for(int i = 0; i < nums.length; i++) {
            for(int j = i+1; j < nums.length; j++) {
                if (nums[j] < nums[i]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
    }
}
