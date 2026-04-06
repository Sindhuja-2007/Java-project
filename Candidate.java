import java.sql.*;

class Candidate
{
    public static void showResults()
    {
        Connection con = null;

        try
        {
            con = DBConnection.getConnection();

            String query =
                "SELECT c.name, COUNT(v.candidate_id) AS total_votes " +
                "FROM votes v " +
                "JOIN candidates c ON v.candidate_id = c.id " +
                "GROUP BY c.name";

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(query);

            System.out.println("\n=== VOTING RESULTS ===");

            while(rs.next())
            {
                System.out.println(
                    rs.getString("name") + " -> " +
                    rs.getInt("total_votes") + " votes"
                );
            }

            con.close();
        }
        catch(Exception e)
        {
            System.out.println("Error: " + e);
        }
    }
}