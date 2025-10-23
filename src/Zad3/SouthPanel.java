package Zad3;

import javax.swing.*;
import java.awt.*;

public class SouthPanel extends JPanel {
    public SouthPanel(){
        setLayout(new FlowLayout(FlowLayout.RIGHT));
        JButton btn = new JButton("Zaloguj");
        JButton btn1 = new JButton("Anuluj");
        add(btn);
        add(btn1);
    }
}
