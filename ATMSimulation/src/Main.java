
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ATM atm = new ATM();
        ATMService service = new ATMService();

        atm.showWelcome();

        System.out.print("Enter Account Number: ");
        String accountNumber = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        Account account = service.login(accountNumber, pin);

        if (account == null) {
            System.out.println("Invalid account number or PIN.");
            sc.close();
            return;
        }

        System.out.println("Welcome, " + account.getHolderName());

        int choice;

        do {
            atm.showMenu();
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    service.checkBalance(account);
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    service.deposit(account, sc.nextDouble());
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    service.withdraw(account, sc.nextDouble());
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter receiver account number: ");
                    String receiver = sc.nextLine();

                    System.out.print("Enter transfer amount: ");
                    service.transfer(account, receiver, sc.nextDouble());
                    break;

                case 5:
                    service.showStatement();
                    break;

                case 6:
                    sc.nextLine();
                    System.out.print("Enter new 4-digit PIN: ");
                    service.changePin(account, sc.nextLine());
                    break;

                case 7:
                    System.out.println("Thank you for using Java ATM!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 7);

        sc.close();
    }
}
