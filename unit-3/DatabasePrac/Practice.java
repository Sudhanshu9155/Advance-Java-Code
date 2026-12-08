package DatabasePrac;

import java.sql.*;

class Practice {
    public static void main(String[] args) {
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/lpu","root","Raj@9155");

            Statement st = con.createStatement();
            System.out.println("Connection established successfully");

            st.executeUpdate(
                "Create table if not exists student("+
                "roll int primary key, " +
                "name varchar(50), " +
                "department varchar(50), " +
                "mark double" +
            ")");

            System.out.println("Table created successfully");

            st.executeUpdate("INSERT INTO student VALUES " +
            "(1,'John Doe','Computer Science',85.5)," +
            "(2,'Jane Smith','Mathematics',92.0)," +
            "(3,'Michael Johnson','Physics',78.5)," +
            "(4,'Emily Davis','Chemistry',88.0)," +
            "(5,'William Brown','Biology',91.5)");

            

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}