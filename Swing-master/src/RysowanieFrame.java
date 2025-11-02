import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;

public class RysowanieFrame extends JFrame {
    public RysowanieFrame() {
        super("Rysowanie");
        JPanel panel = new RysowaniePanel();

        add(panel);

        pack();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
    private class RysowaniePanel extends JPanel {
        public RysowaniePanel() {
            setPreferredSize(new Dimension(400, 400));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2d = (Graphics2D) g;

            // prostokat
            g2d.drawRect(10, 10, 380, 380);
            // kolo
            g2d.drawOval(10, 10, 380, 380);
        }
    }
}


