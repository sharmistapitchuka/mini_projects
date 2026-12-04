
import java.util.ArrayList;

public class ATMService {
    private ArrayList<Account> accounts = new ArrayList<>();
    private ArrayList<Transaction> transactions = new ArrayList<>();

    public ATMService() {
        accounts.add(new Account("1001", "Sharmista", "1234", 10000));
        accounts.add(new Account("1002", "Student", "5678", 5000));
    }

    public Account login(String accountNumber, String pin) {
        for (Account account : accounts) {
            if (account.getAccountNumber().equals(accountNumber)
                    && account.getPin().equals(pin)) {
                return account;
            }
        }
        return null;
    }

    public void checkBalance(Account account) {
        System.out.println("Available Balance: Rs. " + account.getBalance());
    }

    public void deposit(Account account, double amount) {
        if (amount <= 0) {
            System.out.println("Enter a valid amount.");
            return;
        }

        account.deposit(amount);
        transactions.add(new Transaction("Deposit", amount));
        System.out.println("Deposit successful!");
    }

    public void withdraw(Account account, double amount) {
        if (account.withdraw(amount)) {
            transactions.add(new Transaction("Withdrawal", amount));
            System.out.println("Please collect your cash.");
        } else {
            System.out.println("Invalid amount or insufficient balance.");
        }
    }

    public void transfer(Account sender, String receiverNumber, double amount) {
        Account receiver = null;

        for (Account account : accounts) {
            if (account.getAccountNumber().equals(receiverNumber)) {
                receiver = account;
                break;
            }
        }

        if (receiver == null || receiver == sender) {
            System.out.println("Invalid receiver account.");
            return;
        }

        if (amount <= 0 || !sender.withdraw(amount)) {
            System.out.println("Invalid amount or insufficient balance.");
            return;
        }

        receiver.deposit(amount);
        transactions.add(new Transaction("Transfer to " + receiverNumber, amount));
        System.out.println("Money transferred successfully!");
    }

    public void showStatement() {
        System.out.println("\n--- MINI STATEMENT ---");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
        } else {
            for (Transaction transaction : transactions) {
                transaction.display();
            }
        }
    }

    public void changePin(Account account, String newPin) {
        if (newPin.matches("\\d{4}")) {
            account.setPin(newPin);
            System.out.println("PIN changed successfully!");
        } else {
            System.out.println("PIN must contain exactly 4 digits.");
        }
    }
}
