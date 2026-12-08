import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ToAcceptTheRidusofTheCircleFindArea extends JFrame implements ActionListener {

  JLabel l1 = new JLabel("Radius");
  JTextField tf1 = new JTextField();
  JButton b1 = new JButton("Area");
  ToAcceptTheRidusofTheCircleFindArea(){
    setSize(500, 500);
    setVisible(true);
    setLayout(new GridLayout(1, 3));
    add(l1); add(tf1); add(b1);
    b1.addActionListener(this);
  }

 public void actionPerformed(ActionEvent e){
    String s1 = tf1.getText();
    int a = Integer.parseInt(s1);
    double area = a*a*3.14;
    JOptionPane.showMessageDialog(this, area);
  }

  public static void main(String[] args) {
    new ToAcceptTheRidusofTheCircleFindArea();
  }
}
