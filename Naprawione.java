import javax.swing.*;
import java.awt.*;
import java.util.List;

public class Naprawione extends JFrame {

    private JButton startButton = new JButton("Start");
    private JLabel statusLabel = new JLabel("Status: oczekiwanie");

    public Naprawione() {
        setTitle("Naprawione GUI");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new FlowLayout());

        add(startButton);
        add(statusLabel);

        startButton.addActionListener(e -> {
            startButton.setEnabled(false);

            new SwingWorker<Void, String>() {

                @Override
                protected Void doInBackground() throws Exception {
                    for (int i = 1; i <= 5; i++) {
                        Thread.sleep(1000);
                        publish("Pracuję... " + i + "s");
                    }
                    return null;
                }

                @Override
                protected void process(List<String> chunks) {
                    statusLabel.setText(chunks.get(chunks.size() - 1));
                }

                @Override
                protected void done() {
                    statusLabel.setText("Zakończono pomyślnie");
                    startButton.setEnabled(true);
                }

            }.execute();
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new Naprawione().setVisible(true);
        });
    }
}
