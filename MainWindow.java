import javax.swing.*;


public class MainWindow {

    private JFrame window;

    public MainWindow() {
            
        window = new JFrame();
        window.setTitle("TERNARY LOGIC SIM");
        window.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        window.setSize(640, 480);
        window.setResizable(false);
        window.setLocationRelativeTo(null);

    }

    public void show() {
        window.setVisible(true);
    }


}