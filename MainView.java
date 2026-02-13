import javax.swing.*;
import java.awt.*;

public class MainView extends JFrame {

    JTextField userField = new JTextField(15);
    JPasswordField passField = new JPasswordField(15);
    JButton loginButton = new JButton("Zaloguj");
    JLabel statusLabel = new JLabel(" ");

    public MainView() {
        setTitle("Logowanie");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 200);
        setLocationRelativeTo(null);

        setLayout(new GridLayout(4, 2, 5, 5));

        add(new JLabel("Użytkownik:"));
        add(userField);

        add(new JLabel("Hasło:"));
        add(passField);

        add(loginButton);
        add(statusLabel);
    }
    
    public String getUser() {
        return userField.getText();
    }

    public String getPass() {
        return new String(passField.getPassword());
    }

    public void setStatus(String text) {
        statusLabel.setText(text);
    }

    public void setLoginEnabled(boolean enabled) {
        loginButton.setEnabled(enabled);
    }
}
