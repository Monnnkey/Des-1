package Zad3;

import javax.swing.*;
import java.awt.*;

public class Main extends JFrame {
    public Main(){
        super("Logowanie");
        setLayout(new BorderLayout());

        JPanel panel1 = new SouthPanel();
        JPanel panel = new NorthPanel();
        add(panel,BorderLayout.NORTH);
        add(panel1,BorderLayout.SOUTH);
        add(new JTextArea(),BorderLayout.CENTER);

        setSize(400,200);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    public static void main() {
        new Main();
    }
}
