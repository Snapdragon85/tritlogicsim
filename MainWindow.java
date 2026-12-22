import javax.swing.*;
import java.awt.*;

import java.io.File;

import javafx.application.Platform;
import javafx.embed.swing.JFXPanel;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.MediaView;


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

        JFXPanel jfxPanel = new JFXPanel();
        window.add(jfxPanel);
        
        Platform.runLater(() -> {
            File videoFile = new File("chip.mp4");
            Media media = new Media(videoFile.toURI().toString());
            MediaPlayer mediaPlayer = new MediaPlayer(media);
            MediaView mediaView = new MediaView(mediaPlayer);

            mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
            
            StackPane root = new StackPane(mediaView);
            jfxPanel.setScene(new Scene(root));
            mediaPlayer.play();

        });



    }

    public void show() {
        window.setVisible(true);
    }


}