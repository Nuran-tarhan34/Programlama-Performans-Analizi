import java.util.Random;

public class MatrixThreadExample {

    static int N = 1000;
    static int[][] matrix = new int[N][N];

    public static void main(String[] args) throws InterruptedException {

        Random rand = new Random();

        // Matrisi doldur
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = rand.nextInt(100);
            }
        }

        long start = System.nanoTime();

        int numThreads = 4;
        Thread[] threads = new Thread[numThreads];

        int chunkSize = N / numThreads;

        for (int t = 0; t < numThreads; t++) {
            int startRow = t * chunkSize;
            int endRow = (t == numThreads - 1) ? N : startRow + chunkSize;

            threads[t] = new Thread(() -> {
                for (int i = startRow; i < endRow; i++) {
                    for (int j = 0; j < N; j++) {
                        matrix[i][j] = matrix[i][j] * matrix[i][j];
                    }
                }
            });

            threads[t].start();
        }

        for (Thread thread : threads) {
            thread.join();
        }

        long end = System.nanoTime();

        System.out.println("Geçen süre: " + (end - start) + " ns");
    }
}