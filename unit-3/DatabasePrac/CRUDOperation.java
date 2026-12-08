
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class CRUDOperation extends JFrame implements ActionListener {

    Connection con = null;
    Statement stmt;

    JLabel roll = new JLabel("Roll no");
    JLabel name = new JLabel("Name");
    JLabel mark = new JLabel("Mark");

    JTextField rollTextField = new JTextField();
    JTextField nameTextField = new JTextField();
    JTextField markTextField = new JTextField();

    JButton save = new JButton("Save");
    JButton retrive = new JButton("Retrieve");
    JButton update = new JButton("Update");
    JButton delete = new JButton("Delete");

    CRUDOperation() {
        setSize(500, 400);
        setVisible(true);
        setLayout(new GridLayout(5, 2));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        add(roll);
        add(rollTextField);

        add(name);
        add(nameTextField);

        add(mark);
        add(markTextField);

        add(save);
        add(retrive);

        add(update);
        add(delete);

        dbconnect();

        save.addActionListener(this);
        retrive.addActionListener(this);
        delete.addActionListener(this);
        update.addActionListener(this);
    }

    void dbconnect() {
        try {
            String url = "jdbc:mysql://localhost:3306/lpu";
            String user = "root";
            String password = "Raj@9155";

            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(url, user, password);

            System.out.println("Connected Successfully");

            stmt = con.createStatement();

            stmt.executeUpdate(
                "CREATE TABLE IF NOT EXISTS student (" +
                "roll INT PRIMARY KEY, " +
                "name VARCHAR(20), " +
                "mark INT)"
            );

            System.out.println("Table Created Successfully");

        } catch (Exception e) {
            System.out.println("Database Error: " + e.getMessage());
        }
    }

    public void actionPerformed(ActionEvent e) {

        String r = rollTextField.getText();
        String n = nameTextField.getText();
        String m = markTextField.getText();

        try {

            if (e.getSource() == save) {

                String query = "INSERT INTO student VALUES(" +
                    r + ", '" + n + "', " + m + ")";

                stmt.executeUpdate(query);

                JOptionPane.showMessageDialog(this,
                    "Student Saved Successfully");

            }

            else if (e.getSource() == retrive) {

                ResultSet rs = stmt.executeQuery(
                    "SELECT * FROM student WHERE roll=" + r
                );

                if (rs.next()) {

                    nameTextField.setText(rs.getString("name"));
                    markTextField.setText(rs.getString("mark"));

                } else {
                    JOptionPane.showMessageDialog(this,
                        "Student Not Found");
                }
            }

            else if (e.getSource() == update) {

                String query = "UPDATE student SET name='" + n +
                    "', mark=" + m + " WHERE roll=" + r;

                int result = stmt.executeUpdate(query);

                if (result > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Student Updated Successfully");
                } else {
                    JOptionPane.showMessageDialog(this,
                        "Student Not Found");
                }
            }

            else if (e.getSource() == delete) {

                String query = "DELETE FROM student WHERE roll=" + r;

                int result = stmt.executeUpdate(query);

                if (result > 0) {
                    JOptionPane.showMessageDialog(this,
                        "Student Deleted Successfully");

                    rollTextField.setText("");
                    nameTextField.setText("");
                    markTextField.setText("");

                } else {
                    JOptionPane.showMessageDialog(this,
                        "Student Not Found");
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new CRUDOperation();
    }
}
