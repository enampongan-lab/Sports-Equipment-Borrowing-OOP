import java.util.Scanner;

public class Borrower {
    public boolean IDisOnHand = true;
    private String name;

    Borrower(){

    }

    public void IDsurrender(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== Eligibility Check ===");
        
        if(IDisOnHand == true){
            System.out.print("Enter Name: ");
            name = scanner.nextLine();
            IDisOnHand = false;
            System.out.println("You surrendered your ID.");
        }
        else{
            System.out.println("I'm sorry, " + name +"  You can not prove your eligibility without an ID.");
        }

        scanner.close();
    }
}
