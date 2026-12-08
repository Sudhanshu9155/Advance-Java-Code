import java.sql.*;
class Dbconnect
{
    public static void main(String arg[]) throws Exception
    {
        try{
            String url = "jdbc:mysql://localhost:3306/lpu";
            String user = "root";
            String password = "Raj@9155";
            //load the driver class
            Class.forName("com.mysql.cj.jdbc.Driver");
            //Establish the connection
            Connection con = DriverManager.getConnection(url,user,password);
            System.out.println("Connection established");
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }
}