import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class JRadioButtonPrac extends JFrame implements ItemListener {

  JRadioButton b1 = new JRadioButton("Male");
  JRadioButton b2 = new JRadioButton("Female");
  JLabel l1 = new JLabel();

  JRadioButtonPrac(){
    setSize(500, 400);
    setVisible(true);
    setLayout(new FlowLayout());
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    ButtonGroup bg = new ButtonGroup();
    bg.add(b1);
    bg.add(b2);
    
    add(b1); add(b2); add(l1);
    b1.addItemListener(this);
    b2.addItemListener(this);
  }
  public void itemStateChanged(ItemEvent e){
    if(b1.isSelected()) l1.setText(b1.getText());
    else l1.setText(b2.getText());
  } 

  public static void main(String[] args) {
    new JRadioButtonPrac();
  }
}
