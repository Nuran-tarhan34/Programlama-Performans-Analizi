import java.util.Random;

public class ArrayThreadExample {

    static int N = 1000000; // dizi boyutu
    static int[] array = new int[N];

    public static void main(String[] args) throws InterruptedException {

        Random rand = new Random();

        // Diziyi rastgele doldur
        for (int i = 0; i < N; i++) {
            array[i] = rand.nextInt(100);
        }

        long start = System.nanoTime();

        // Thread sayısı
        int numThreads = 4;

        Thread[] threads = new Thread[numThreads];

        int chunkSize = N / numThreads;

        for (int i = 0; i < numThreads; i++) {
            int startIdx = i * chunkSize;
            int endIdx = (i == numThreads - 1) ? N : startIdx + chunkSize;

            threads[i] = new Thread(() -> {
                for (int j = startIdx; j < endIdx; j++) {
                    array[j] = array[j] * array[j]; // kare alma
                }
            });

            threads[i].start();
        }

        // Threadlerin bitmesini bekle
        for (Thread t : threads) {
            t.join();
        }

        long end = System.nanoTime();

        System.out.println("Geçen süre: " + (end - start) + " ns");
    }
}