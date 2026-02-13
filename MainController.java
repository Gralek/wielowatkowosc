import javax.swing.SwingWorker;

public class MainController {

    private MainView view;
    private UzytkownikModel model;

    public MainController(MainView view, UzytkownikModel model) {
        this.view = view;
        this.model = model;

        view.loginButton.addActionListener(e -> zaloguj());
    }

    private void zaloguj() {
        String user = view.getUser();
        String pass = view.getPass();

        view.setLoginEnabled(false);
        view.setStatus("Trwa weryfikacja danych...");

        new SwingWorker<Boolean, Void>() {

            @Override
            protected Boolean doInBackground() {
                return model.walidujLogowanie(user, pass);
            }

            @Override
            protected void done() {
                try {
                    boolean ok = get();
                    view.setStatus(
                            ok ? "Logowanie pomyślne" : "Błędny login lub hasło"
                    );
                } catch (Exception e) {
                    view.setStatus("Błąd aplikacji");
                }
                view.setLoginEnabled(true);
            }

        }.execute();
    }
}
