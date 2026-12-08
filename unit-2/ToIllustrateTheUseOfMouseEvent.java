import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ToIllustrateTheUseOfMouseEvent extends JFrame implements MouseListener {

  JLabel l1 = new JLabel("Mouse Testing");

  ToIllustrateTheUseOfMouseEvent(){
    setSize(200, 200);
    setVisible(true);
    setLayout(new FlowLayout());
    add(l1);
    addMouseListener(this);
  }
  public void mouseEntered(MouseEvent e){
    l1.setText("MouseEntered");
  }
   public void mouseExited(MouseEvent e){
    l1.setText("MouseExited");
  }
   public void mousePressed(MouseEvent e){
    l1.setText("MousePressed");
  }
   public void mouseReleased(MouseEvent e){
    l1.setText("MouseReleased");
  }
   public void mouseClicked(MouseEvent e){
    l1.setText("MouseClicked");
  }
  public static void main(String[] args) {
    new ToIllustrateTheUseOfMouseEvent();
  }
}


//!ActionListener

//*1: ActionPerformed

//!MouseListener

//*  1: mouseEntered
//*  2: mouseExit
//*  3: mousePressed
//*  4: mouseReleased
//*  5: mouseClicked