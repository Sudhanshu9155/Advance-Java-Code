import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class DesignAFrame2 extends JFrame implements ActionListener{
  
  JLabel l1 = new JLabel("Enter your first number: ");
  JLabel l2 = new JLabel("Enter your second number: ");
  JLabel l3 = new JLabel("Result: ");

  JTextField tf1 = new JTextField(10);
  JTextField tf2 = new JTextField(10);
  JTextField tf3 = new JTextField(10);

  JButton b1 = new JButton("Add");
  JButton b2 = new JButton("Sub");

  DesignAFrame2(){
    setSize(600, 400);
    setVisible(true);
    setLayout(new FlowLayout());
    add(l1); add(tf1); add(l2); add(tf2); add(b1); add(b2); add(l3); add(tf3);
    b1.addActionListener(this);
    b2.addActionListener(this);
  }

  public void actionPerformed(ActionEvent e){
    String s1 = tf1.getText();
    String s2 = tf2.getText();
    int a = Integer.parseInt(s1);
    int b = Integer.parseInt(s2);
    int c;
    if(e.getSource() == b1){
      c = a+b;
    }
    else{
      c = a-b;
    }
    tf3.setText(String.valueOf(c));
  }

  public static void main(String[] args) {
    new DesignAFrame2();
  }
}
