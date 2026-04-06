import java.sql.*;

class DBConnection
{
    static Connection con = null;

    public static Connection getConnection()
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/votingdb",
                "root",
                "root"
            );
        }
        catch(Exception e)
        {
            System.out.println("DB Error: " + e);
        }
        return con;
    }
}