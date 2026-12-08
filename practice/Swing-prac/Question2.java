// import javax.swing.*;
// import java.awt.*;
// import java.awt.event.*;

// public class Question2 extends JFrame implements ActionListener{

//   JTextField textField = new JTextField(20);
//   JRadioButton option1 = new JRadioButton("Celsius to Fahrenheit");
//   JRadioButton option2 = new JRadioButton("Fahrenheit to Celsius");
//   JButton convertButton = new JButton("Convert");
//   JButton clearButton = new JButton("Clear");
//   JLabel resultLabel = new JLabel("");


//   Question2(){
//     setTitle("Temperature Converter");
//     setSize(400, 200);
//     setVisible(true);
//     setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//     setLayout(new GridLayout(4, 2));
//     add(textField);
//     add(option1);
//     add(option2);
//     add(convertButton);
//     add(clearButton);
//     add(resultLabel);
//     convertButton.addActionListener(this);
//     clearButton.addActionListener(this);
//   }

//   public void actionPerformed(ActionEvent e){
//     if(e.getSource() == convertButton){
//       String input = textField.getText();
//       if(input.isEmpty()){
//         JOptionPane.showMessageDialog(this, "Please enter a temperature value", "Error", JOptionPane.ERROR_MESSAGE);
//       }
//       else{
//         double temp = Double.parseDouble(input);
//         if(option1.isSelected()){
//           double result = (temp * 9/5) + 32; 
//           resultLabel.setText(String.format("%.2f Celsius = %.2f Fahrenheit", temp, result));
//         }
//         else if(option2.isSelected()){
//           double result = (temp - 32) * 5/9; 
//           resultLabel.setText(String.format("%.2f Fahrenheit = %.2f Celsius", temp, result));
//         }
//         else{
//           JOptionPane.showMessageDialog(this, "Please select a conversion option", "Error", JOptionPane.ERROR_MESSAGE);
//         }

//       }

//       }
//       else if(e.getSource() == clearButton){
//         textField.setText("");
//         option1.setSelected(false);
//         option2.setSelected(false);
//         resultLabel.setText("");
//     }
//   }

//   public static void main(String[] args) {
//     new Question2();
//   }
  
// }
