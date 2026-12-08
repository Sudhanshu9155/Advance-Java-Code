import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToAddTwoUsingGridLayout extends JFrame implements ActionListener {

  JLabel l1 = new JLabel("Enter your first number: ");
  JLabel l2 = new JLabel("Enter your second number: ");
  JLabel l3 = new JLabel("Result: ");

  JTextField tf1 = new JTextField(10);
  JTextField tf2 = new JTextField(10);
  JTextField tf3 = new JTextField(10);

  JButton b1 = new JButton("Add");
  JButton b2 = new JButton("Sub");

  ToAddTwoUsingGridLayout(){
    setSize(800, 500);
    setVisible(true);
    setTitle("Sudhanshu kumar KA website");
    setLayout(new GridLayout(4,2));
    add(l1); add(tf1);
    add(l2); add(tf2);
    add(b1); add(b2);
    add(l3); add(tf3);
    l1.setForeground(Color.GREEN);
    b1.setForeground(Color.WHITE);
    // b1.setBackground(Color.BLUE);
    Color c = new Color(176,100,160);
    b1.setBackground(c);
    Font f = new Font("Italic", Font.BOLD, 20);
    l1.setFont(f);
    b1.setFont(f);
    b1.addActionListener(this);
    b2.addActionListener(this);
  }
  public void actionPerformed(ActionEvent e) {

    String s1 = tf1.getText();
    int a = Integer.parseInt(s1);

    String s2 = tf2.getText();
    int b = Integer.parseInt(s2);

    int c;

    if (e.getActionCommand().equals("Add")) {
        c = a + b;
    } else {
        c = a - b;
    }

    JOptionPane.showMessageDialog(this, c);
    String s3 = Integer.toString(c);
    tf3.setText(s3);
    }

  public static void main(String[] args) {
    new ToAddTwoUsingGridLayout();
  }
}

// ! default layout

// Jframe = BoarderLayout
// JPanel = FlowLayout
