import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

public class ObrazFrame extends JFrame {

    public ObrazFrame() {
        super("Program obrazkowy");

        JPanel obrazPanel = new ObrazPanel();
        add(obrazPanel);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setVisible(true);
    }

    private class ObrazPanel extends JPanel {

        private BufferedImage image;

        public ObrazPanel() {
            super();

            File imageFile = new File("fryta.jpeg");
            try {
                image = ImageIO.read(imageFile);
            } catch (IOException e) {
                System.err.println("Blad odczytu obrazka");
                e.printStackTrace();
            }

            if (image != null) {
                Dimension dimension = new Dimension(image.getWidth(), image.getHeight());
                setPreferredSize(dimension);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            if (image != null) {
                Graphics2D g2d = (Graphics2D) g;
                g2d.drawImage(image, 0, 0, this);
            }
        }
    }
}


