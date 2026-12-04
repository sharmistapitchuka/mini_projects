
public class ATM {
    public void showWelcome() {
        System.out.println("\n================================");
        System.out.println("       WELCOME TO JAVA ATM");
        System.out.println("================================");
    }

    public void showMenu() {
        System.out.println("\n1. Balance Enquiry");
        System.out.println("2. Cash Deposit");
        System.out.println("3. Cash Withdrawal");
        System.out.println("4. Money Transfer");
        System.out.println("5. Mini Statement");
        System.out.println("6. Change PIN");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }
}
