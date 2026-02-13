import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            MainView view = new MainView();
            UzytkownikModel model = new UzytkownikModel();
            new MainController(view, model);
            view.setVisible(true);
        });
    }
}
