import javax.swing.*;
import java.awt.*;




public class MainWindow {

    private JFrame window;
    Color NAVY = new Color(0,0,120);

    public MainWindow() {
            
        window = new JFrame();
        window.setTitle("TERNARY LOGIC SIM");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(640, 480);
        window.setResizable(true);
        window.setLocationRelativeTo(null);
        window.getContentPane().setBackground(NAVY);
        
        ImageIcon image = new ImageIcon("logo.png");
        window.setIconImage(image.getImage());


    }

    public void show() {
        window.setVisible(true);
    }


}