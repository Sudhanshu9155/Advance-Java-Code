import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyEventPrac extends JFrame {

    JLabel l1 = new JLabel("Type something:");
    TextField t1 = new TextField(20);
    JLabel l2 = new JLabel();

    KeyEventPrac() {

        setSize(400, 200);
        setTitle("Key Event Practice");
        setLayout(new FlowLayout());

        add(l1);
        add(t1);
        add(l2);

        // Listen for keyboard events on TextField

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);

        t1.addKeyListener(new KeyAdapter() {
            int count = 0;
          public void keyPressed(KeyEvent e){
            count++;
            char ch = e.getKeyChar();
            if (Character.isLetterOrDigit(ch) || ch == ' ') {

            // Convert character to uppercase
            ch = Character.toUpperCase(ch);

            // Add it to the text field
            t1.setText(t1.getText() + ch);
            l2.setText("count "+ count);
            

            // Stop normal processing of the key
            e.consume();
            }
          }
        } );
    }

    public static void main(String[] args) {
        new KeyEventPrac();
    }
}
