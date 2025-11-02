import java.awt.EventQueue;

public class Main {
    public static void main(String[] args) {
        EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new PierwszeOkno();
                new ObslugaPrzyciskow();
                new RysowanieFrame();
                new ObrazFrame();
                new ActionFrame();
                new Klawiatura();
                new Myszka();
                new PolaTekstoweFrame();
            }
        });
    }
}
