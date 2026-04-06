
import java.util.Scanner;

class VotingSystem
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        int choice = 0; 

        while(choice != 3) 
        {
            System.out.println("\n=== ONLINE VOTING SYSTEM ===");
            System.out.println("1. Cast Vote");
            System.out.println("2. View Results");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    Voter.vote();
                    break;

                case 2:
                    Candidate.showResults();
                    break;

                case 3:
                    System.out.println("Exiting system...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }
        sc.close();
    }
}