import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MouseClickEvent extends JFrame {

  JLabel l1 = new JLabel("welcome");

  MouseClickEvent() {
    setSize(500, 500);
    setVisible(true);
    setLayout(new FlowLayout());
    add(l1);
    addMouseListener(new MouseAdapter() {
      public void mouseClicked(MouseEvent e) {
        // l1.setText("Mouse Clicked!");
        JOptionPane.showMessageDialog(null, "mouse clicked");
      }
    });
  }

  public static void main(String[] args) {
    new MouseClickEvent();
  }
}
