import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JCheckBoxPrac extends JFrame implements ItemListener{

  JCheckBox c1 = new JCheckBox("Java");
  JCheckBox c2 = new JCheckBox("C++");
  JCheckBox c3 = new JCheckBox("Python");
  JLabel l1 = new JLabel("");

  JCheckBoxPrac(){
    setSize(500, 400);
    setVisible(true);
    setLayout(new FlowLayout());
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    add(c1); add(c2); add(c3); add(l1);
    c1.addItemListener(this);
    c2.addItemListener(this);
    c3.addItemListener(this);
  }

  public void itemStateChanged(ItemEvent e){
    String str = "Selected: ";
    if(c1.isSelected()) str += " Java";
    if(c2.isSelected()) str += " C++";
    if(c3.isSelected()) str += " Python";
    l1.setText(str);
  }

  public static void main(String[] args) {
    new JCheckBoxPrac();
  }
}
