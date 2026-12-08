// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.*;

// public class Question5 extends JFrame implements ActionListener{
// JLabel name = new JLabel("Enter your name:");
// JTextField nameField = new JTextField(20);
// JLabel rollno = new JLabel("Enter your roll number:");
// JTextField rollnoField = new JTextField(20);
// JLabel gender = new JLabel("Select your gender:");
// JRadioButton male = new JRadioButton("Male");
// JRadioButton female = new JRadioButton("Female");
// JLabel course = new JLabel("Select your course:");
// JComboBox<String> combo = new JComboBox<>();
// JButton register = new JButton("Register");
// JButton reset = new JButton("Reset");

// Question5(){
//   setTitle("Registration Form");
//   setSize(400, 300);
//   setVisible(true);
//   setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//   setLayout(new GridLayout(6, 2));
//   add(name);
//   add(nameField);
//   add(rollno);
//   add(rollnoField);
//   add(gender);
//   add(male);
//   add(female);
//   add(course);
//   combo.addItem("Java");
//   combo.addItem("C++");
//   combo.addItem("Python");
//   add(combo);
//   add(register);
//   add(reset);

//   register.addActionListener(this);
//   reset.addActionListener(this);
// }

// public void actionPerformed(ActionEvent e){
//   if(e.getSource() == register){
//     String name = nameField.getText();
//     String rollno = rollnoField.getText();
//     String maleText = male.getText();
//     String femaleText = female.getText();
//     String gender = male.isSelected() ? maleText : female.isSelected() ? femaleText : "";
//     String course = (String) combo.getSelectedItem();
//     if(name.isEmpty() || rollno.isEmpty() || gender.isEmpty() || course.isEmpty()){
//       JOptionPane.showMessageDialog(this, "Please fill all the fields", "Error", JOptionPane.ERROR_MESSAGE);
//     }else{
//       JOptionPane.showMessageDialog(this, "Registration successful\nName: " + name + "\nRoll Number: " + rollno + "\nGender: " + gender + "\nCourse: " + course, "Success", JOptionPane.INFORMATION_MESSAGE);
//     }
//   }
//   else{
//     nameField.setText("");
//     rollnoField.setText("");
//     male.setSelected(false);
//     female.setSelected(false);
//     combo.setSelectedIndex(0);
    
//   }
// }

//   public static void main(String[] args){
//     new Question5();
//   }
// }
