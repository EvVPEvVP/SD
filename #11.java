import java.util.Arrays;
import java.util.Random;

public class SimpleParallelSum {
    private static final int SIZE = 1000000;

    public static void main(String[] args) {
        int[] data = new int[SIZE];
        Random random = new Random();
        for (int i = 0; i < SIZE; i++) {
            data[i] = random.nextInt(100);
        }

        int sum = Arrays.stream(data).parallel().sum();
        System.out.println("Sum of all elements: " + sum);
    }
}
