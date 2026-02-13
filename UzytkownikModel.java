public class UzytkownikModel {

    public boolean walidujLogowanie(String user, String pass) {
        try {
            Thread.sleep(2500);
        } catch (InterruptedException ignored) {}

        return user.equals("admin") && pass.equals("haslo123");
    }
}
