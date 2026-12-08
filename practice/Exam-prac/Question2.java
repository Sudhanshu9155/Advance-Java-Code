// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.*;

// public class Question2 extends JFrame {
//     JPanel draw = new JPanel();
//     JLabel coordinates = new JLabel("Coordinates: ");
//     Question2() {
//         setTitle("Mouse Coordinates");
//         setSize(500, 400);
//         setVisible(true);
//         setLayout(new BorderLayout());
//         draw.setBackground(Color.WHITE);
//         add(draw, BorderLayout.CENTER);
//         add(coordinates, BorderLayout.NORTH);
//         draw.addMouseMotionListener(new MouseMotionAdapter() {
//             public void mouseMoved(MouseEvent e) {
//                 coordinates.setText("X: " + e.getX() + "  Y: " + e.getY());
//             }
//         });
//         draw.addMouseListener(new MouseAdapter() {
//             public void mouseEntered(MouseEvent e) {
//                 draw.setBackground(Color.YELLOW);
//             }
//             public void mouseExited(MouseEvent e) {
//                 draw.setBackground(Color.WHITE);
//                 coordinates.setText("Coordinates: ");
//             }
//         });
//     }
//     public static void main(String[] args) {
//         new Question2();
        
//     }
// }