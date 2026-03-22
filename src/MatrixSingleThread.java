import java.util.Random;

public class MatrixSingleThread {

    static int N = 1000;
    static int[][] matrix = new int[N][N];

    public static void main(String[] args) {

        Random rand = new Random();

        // Matrisi rastgele doldur
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = rand.nextInt(100);
            }
        }

        long start = System.nanoTime();

        // Tek thread ile işlem
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matrix[i][j] = matrix[i][j] * matrix[i][j];
            }
        }

        long end = System.nanoTime();

        System.out.println("Geçen süre: " + (end - start) + " ns");
    }
}