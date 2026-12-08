import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class MouseMotionListenerPrac extends JFrame implements MouseMotionListener {

  JLabel l1 = new JLabel("welcome");

  MouseMotionListenerPrac(){
    setSize(500, 400);
    setVisible(true);
    setLayout(new FlowLayout());
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    add(l1);
    addMouseMotionListener(this);
  }
  public void mouseMoved(MouseEvent e){
   int x = e.getX();
   int y = e.getY();
   l1.setText("Mouse Move" +" X="+x+ " y="+y);
  }
  public void mouseDragged(MouseEvent e){
    int x = e.getX();
   int y = e.getY();
   l1.setText("Mouse Dragged" +" X="+x+ " y="+y);
  }

  public static void main(String[] args) {
    new MouseMotionListenerPrac();
  }
}
