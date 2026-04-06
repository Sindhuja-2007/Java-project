import java.sql.*;
import java.util.Scanner;

class Voter
{
    public static void vote()
    {
        Connection con = null;

        try
        {
            con = DBConnection.getConnection();
            Scanner sc = new Scanner(System.in);

            System.out.print("Enter Voter ID: ");
            int voterId = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Voter Name: ");
            String voterName = sc.nextLine();

            String checkQuery = "SELECT * FROM votes WHERE voter_id = " + voterId;
            Statement stCheck = con.createStatement();
            ResultSet rsCheck = stCheck.executeQuery(checkQuery);

            if(rsCheck.next())
            {
                System.out.println(" You have already voted!");
                return;
            }

            //  Show candidates
            Statement st1 = con.createStatement();
            ResultSet rs = st1.executeQuery("SELECT * FROM candidates");

            System.out.println("\nAvailable Candidates:");
            while(rs.next())
            {
                System.out.println(rs.getInt("id") + " - " + rs.getString("name"));
            }

            System.out.print("Enter Candidate ID: ");
            int candidateId = sc.nextInt();

            String insertQuery =
                "INSERT INTO votes (voter_id, voter_name, candidate_id) VALUES("
                + voterId + ", '" + voterName + "', " + candidateId + ")";

            Statement st2 = con.createStatement();
            st2.executeUpdate(insertQuery);

            System.out.println(" Vote cast successfully");

            con.close();
        }
        catch(Exception e)
        {
            System.out.println("Error: " + e);
        }
    }
}