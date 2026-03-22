import java.util.Random;

public class ArraySingleThread {

    static int N = 1000000;
    static int[] array = new int[N];

    public static void main(String[] args) {

        Random rand = new Random();

        // Diziyi doldur
        for (int i = 0; i < N; i++) {
            array[i] = rand.nextInt(100);
        }

        long start = System.nanoTime();

        // TEK THREAD (normal for döngüsü)
        for (int i = 0; i < N; i++) {
            array[i] = array[i] * array[i];
        }

        long end = System.nanoTime();

        System.out.println("Geçen süre: " + (end - start) + " ns");
    }
}