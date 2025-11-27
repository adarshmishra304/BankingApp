import java.util.*;

class BankAccount {
    String accountNumber;
    String name;
    double balance;
    ArrayList<String> transactions = new ArrayList<>();

    BankAccount(String accNo, String name) {
        this.accountNumber = accNo;
        this.name = name;
        this.balance = 0;
        transactions.add("Account created with balance 0");
    }

    void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Deposit amount must be positive!");
            return;
        }
        balance += amount;
        transactions.add("Deposited: " + amount + " | Balance: " + balance);
        System.out.println("Deposit successful!");
    }

    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return;
        }
        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return;
        }
        balance -= amount;
        transactions.add("Withdrawn: " + amount + " | Balance: " + balance);
        System.out.println("Withdrawal successful!");
    }

    void printBalance() {
        System.out.println("Current Balance: " + balance);
    }

    void printTransactions() {
        System.out.println("\n--- Transaction History ---");
        for (String t : transactions) {
            System.out.println(t);
        }
    }
}

public class BankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BankAccount account = null;
        int choice,i=0;

        while (true) {
            System.out.println("\n=== BANKING APPLICATION ===");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();
                // if(i==1){
                //     if(choice==1)
                //     {
                //         System.out.println("Account already created!");
                //         continue;
                //     }
                // }
            switch (choice) {

                case 1:
                    if (account != null) {
                        System.out.println("Account already created!");
                        break;
                    }
                    System.out.print("Enter Account Number: ");
                    String accNo = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    account = new BankAccount(accNo, name);
                    System.out.println("Account created successfully!");
                    i++;
                    break;

                case 2:
                    if (account == null) {
                        System.out.println("No account created yet!");
                        break;
                    }
                    System.out.print("Enter amount to deposit: ");
                    account.deposit(sc.nextDouble());
                    break;

                case 3:
                    if (account == null) {
                        System.out.println("No account created yet!");
                        break;
                    }
                    System.out.print("Enter amount to withdraw: ");
                    account.withdraw(sc.nextDouble());
                    break;

                case 4:
                    if (account == null) {
                        System.out.println("No account created yet!");
                        break;
                    }
                    account.printBalance();
                    break;

                case 5:
                    if (account == null) {
                        System.out.println("No account created yet!");
                        break;
                    }
                    account.printTransactions();
                    break;

                case 6:
                    System.out.println("Thank you for using the Banking Application!");
                     sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }

    }
}
