import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JComboBoxPrac extends JFrame implements ItemListener {
    JComboBox<String> c1 = new JComboBox<>();
    JLabel l1 = new JLabel("");

    JComboBoxPrac() {
        setSize(500, 400);
        setVisible(true);
        setLayout(new FlowLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        c1.addItem("Java");
        c1.addItem("C++");
        c1.addItem("DSA");
        c1.addItem("Python");
        add(c1);
        add(l1);
        c1.addItemListener(this);
    }
    public void itemStateChanged(ItemEvent e) {
        String str = (String) c1.getSelectedItem();
        l1.setText(str);
    }
    public static void main(String[] args) {
        new JComboBoxPrac();
    }
}


//mouseevent, mouseMotionListner and keyEvent use //!use Adapter for one methode
