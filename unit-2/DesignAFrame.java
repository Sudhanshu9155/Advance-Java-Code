import javax.swing.*;

public class DesignAFrame extends JFrame {

  //!first way

  JLabel l1 = new JLabel("Name");
  JLabel l2 = new JLabel("Roll Number");
  JTextField t1 = new JTextField(); 
  JTextField t2 = new JTextField();
  JButton b1 = new JButton("Save");

  DesignAFrame(){
    setSize(400, 200);
    setVisible(true);
    setTitle("hello");
    setLocation(200, 300);

    setLayout(null);
    

  }

  public static void main(String[] args) {
    //! first way
    new DesignAFrame();
    //! Second way
    // JFrame f1 = new JFrame("Student application form");
    // f1.setSize(500, 400);
    // f1.setVisible(true);
    
  }
}
