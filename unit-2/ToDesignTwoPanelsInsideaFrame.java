import javax.swing.*;
import java.awt.*;
public class ToDesignTwoPanelsInsideaFrame extends JFrame{


  JPanel p1 = new JPanel();
  JPanel p2 = new JPanel();
  JLabel l1 = new JLabel("1st Panel");
  JLabel l2 = new JLabel("2nd Panel");
  

  ToDesignTwoPanelsInsideaFrame(){
    setSize(500, 500);
    setVisible(true);
    setLayout(new GridLayout(2,1));
    add(p1); add(p2); p1.add(l1); p2.add(l2);
    l1.setForeground(Color.ORANGE);
    l2.setForeground(Color.BLACK);
    Font f = new Font("Arial", Font.BOLD, 20);
    l1.setFont(f);
    l2.setFont(f);
    p1.setBackground(Color.BLACK);
    p2.setBackground(Color.ORANGE);
  }

  public static void main(String[] args) {
    new ToDesignTwoPanelsInsideaFrame();
  }
}
