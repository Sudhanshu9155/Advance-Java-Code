// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.*;

// public class ExamPrac extends JFrame implements ActionListener {
//   JLabel name = new JLabel("Enter your name:");
//   JTextField nameField = new JTextField(20);
//   JComboBox<String> jBox = new JComboBox<>();
//   JRadioButton excellent = new JRadioButton("Excellent");
//   JRadioButton good = new JRadioButton("Good");
//   JRadioButton average = new JRadioButton("Average");
//   JRadioButton poor = new JRadioButton("Poor");
//   JPanel ratingPanel = new JPanel();
//   JLabel comment = new JLabel("comment");
//   JTextArea commTextArea = new JTextArea();
//   JButton submit = new JButton("Submit");
//   JButton clear = new JButton("clear");

//   ExamPrac() {
//     setSize(500, 500);
//     setVisible(true);
//     setLayout(new GridLayout(5, 2));
//     add(name);
//     add(nameField);
    
//     jBox.addItem("Java");
//     jBox.addItem("C++");
//     jBox.addItem("Python");
//     jBox.addItem("JavaScript");
//     add(jBox);

//     ratingPanel.add(excellent);
//     ratingPanel.add(good);
//     ratingPanel.add(average);
//     ratingPanel.add(poor);
//     add(ratingPanel);

//     add(comment);
//     add(commTextArea);
//     add(submit);
//     add(clear);

//     Color originalColor = submit.getBackground();
//     Font originalFont = submit.getFont();

//     submit.addActionListener(this);
//     clear.addActionListener(this);

//     submit.addMouseListener(new MouseAdapter() {
//       public void mouseEntered(MouseEvent e) { 
//         submit.setBackground(Color.GREEN); 
//         submit.setFont(originalFont.deriveFont(Font.BOLD));
//        }
//        public void mouseExited(MouseEvent e) { 
//         submit.setBackground(originalColor); 
//         submit.setFont(originalFont); 
//       }
//     });

//   }

//   public void actionPerformed(ActionEvent e) {
//     if (e.getSource() == submit) {
//       String name = nameField.getText();
//       String language = (String) jBox.getSelectedItem();
//       String rating = "";
//       if (excellent.isSelected()) {
//         rating = "Excellent";
//       } else if (good.isSelected()) {
//         rating = "Good";
//       } else if (average.isSelected()) {
//         rating = "Average";
//       } else if (poor.isSelected()) {
//         rating = "Poor";
//       }
//       String comment = commTextArea.getText();

//       String details = "Name: " + name +
//           "\nLanguage: " + language +
//           "\nRating: " + rating +
//           "\nComment: " + comment;

//       JOptionPane.showMessageDialog(
//           this,
//           details);
//     }
//     if(e.getSource() == clear){
//       nameField.setText("");
//       excellent.setSelected(false);
//       good.setSelected(false);
//       average.setSelected(false);
//       poor.setSelected(false);
//       jBox.setSelectedIndex(0);
//       commTextArea.setText("");
//     }
//   }

//   public static void main(String[] args) {
//     new ExamPrac();
//   }
// }
