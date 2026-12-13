import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        VendingMachine machine = new VendingMachine();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--------------------------------");
            machine.displayJuices();
            System.out.print("\nEnter Juice Code (or RESTOCK / EXIT): ");
            String code = sc.next();

            if (code.equalsIgnoreCase("EXIT")) {
                System.out.println("Thank you for using the Juice Vending Machine!");
                break;
            }

            if (code.equalsIgnoreCase("RESTOCK")) {
                System.out.print("Enter Juice Code to restock: ");
                String restockCode = sc.next();
                System.out.print("Enter quantity to add: ");
                int qty = sc.nextInt();
                machine.restockJuice(restockCode, qty);
                continue;
            }

            System.out.print("Insert Cash (Rs.): ");
            double cash = sc.nextDouble();

            machine.buyJuice(code, cash);
        }

        sc.close();
    }
}