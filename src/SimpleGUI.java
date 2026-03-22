import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class SimpleGUI extends JFrame {

    private JTextArea textArea;
    private JButton generateButton;

    public SimpleGUI() {
        setTitle("Ödev GUI");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        textArea = new JTextArea();
        textArea.setEditable(false);

        generateButton = new JButton("Diziyi Oluştur ve Karelerini Al");

        generateButton.addActionListener(e -> {
            int N = 10; // 100'den küçük olmalı
            int[] array = new int[N];
            Random rand = new Random();

            StringBuilder sb = new StringBuilder();
            sb.append("Orijinal Dizi:\n");

            for (int i = 0; i < N; i++) {
                array[i] = rand.nextInt(10);
                sb.append(array[i]).append(" ");
            }

            sb.append("\n\nKareleri Alınmış Dizi:\n");

            for (int i = 0; i < N; i++) {
                array[i] = array[i] * array[i];
                sb.append(array[i]).append(" ");
            }

            textArea.setText(sb.toString());
        });

        setLayout(new BorderLayout());
        add(generateButton, BorderLayout.NORTH);
        add(new JScrollPane(textArea), BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new SimpleGUI().setVisible(true);
        });
    }
}