package Zad3;

import javax.swing.*;
import java.awt.*;

public class NorthPanel extends JPanel {
    public NorthPanel(){
        setLayout(new FlowLayout());
        JLabel label = new JLabel("Panel Logowania");
        setBackground(Color.CYAN);
        add(label);
    }
}
