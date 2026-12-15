import java.util.Scanner;
import java.time.LocalDate;

public class SportsBorrowing {
    public static void main(String[] args) {
        String BorrowableItems[] = {"ball", "racket", "scoreboard", "mats"};
        Scanner scanner = new Scanner(System.in);
        String item;
        int quantity = 25;

        System.out.println("Select the equipment you want to borrow:");
        System.out.println("1. ball");
        System.out.println("2. racket");
        System.out.println("3. scoreboard");
        System.out.println("4. mats\n");

        do {
            System.out.print("Enter the name of the equipment to be borrowed: ");
            item = scanner.nextLine();
            if (item.equals(BorrowableItems[0]) || item.equals(BorrowableItems[1]) || item.equals(BorrowableItems[2]) || item.equals(BorrowableItems[3])) {
                break;
            } else {
                System.out.println("The equipment you entered is not available.");
            }
        } while (item != BorrowableItems[0] || item != BorrowableItems[1] || item != BorrowableItems[2] || item != BorrowableItems[3]);
        

        System.out.print("Enter the duration in hours: ");
        int duration = scanner.nextInt();

        System.out.print("Enter the amount to be borrowed: ");
        int demand = scanner.nextInt();

        Equipment equip = new Equipment(item, duration, demand, quantity);
        Borrower Borrower = new Borrower();

        boolean isAvailable = equip.getavailability(demand, quantity);
        equip.borrowing(isAvailable, Borrower);

        LocalDate BorrowDate = LocalDate.now();
        System.out.println("Borrow Date: "+ BorrowDate);

        scanner.close();
    }
}
