// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.*;

// public class Question1 extends JFrame implements ActionListener{ 

//   JLabel username = new JLabel("Username:");
//   JTextField usernameField = new JTextField(20);
//   JLabel password = new JLabel("Password:");
//   JPasswordField passwordField = new JPasswordField(20);
//   JButton loginButton = new JButton("Login");
//   JButton clearButton = new JButton("Clear");

//   Question1(){
    
//     setTitle("Login Form");
//     setSize(400, 200);
//     setVisible(true);
//     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     setLayout(new GridLayout(3, 2));

//     add(username);
//     add(usernameField);
//     add(password);
//     add(passwordField);
//     add(loginButton);
//     add(clearButton);

//     loginButton.addActionListener(this);
//     clearButton.addActionListener(this);
//   }

//   public void actionPerformed(ActionEvent e){
//     if(e.getSource() == loginButton){
//       String user = usernameField.getText();
//       String pass = new String(passwordField.getPassword());
//      if(user.isEmpty() || pass.isEmpty()){
//         JOptionPane.showMessageDialog(this, "Please enter both username and password", "Error", JOptionPane.ERROR_MESSAGE);
//       }else{
//         JOptionPane.showMessageDialog(this, "Login successful", "Success", JOptionPane.INFORMATION_MESSAGE);
//       }
//     }else if(e.getSource() == clearButton){
//       usernameField.setText("");
//       passwordField.setText("");
//     }
//   }
//   public static void main(String[] args) {
//     new Question1();
//   }
// }
