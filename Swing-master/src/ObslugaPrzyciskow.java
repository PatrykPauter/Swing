import javax.swing.JButton;
import javax.swing.JFrame;
import java.awt.*;

public class ObslugaPrzyciskow extends JFrame {

    public ObslugaPrzyciskow() {
        super( "Not Hello World" );
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(300, 100);
        setLocation(50,50);

        //Layout flow
        //setLayout(new FlowLayout());
        //Layout grid
        setLayout(new GridLayout(2, 6));
        for(int i=0; i<10; i++)
            add(new JButton(""+(i+1)));

        setVisible(true);
    }

}
