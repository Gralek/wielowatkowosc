import javax.swing.*;
import java.awt.*;

public class Zawieszone extends JFrame {

    private JButton startButton = new JButton("Start");
    private JLabel statusLabel = new JLabel("Status: oczekiwanie");

    public Zawieszone() {
        setTitle("Zawieszające GUI");
        setSize(500, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(startButton);
        add(statusLabel);

        startButton.addActionListener(e -> {
            for (int i = 1; i <= 5; i++) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException ignored) {}

                statusLabel.setText("Pracuję... " + i + "s");
            }
            statusLabel.setText("Zakończono blokadę.");
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Zawieszone().setVisible(true);
        });
    }
}
