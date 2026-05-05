import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // LOGIN
        System.out.println("===== LOGIN =====");
        System.out.print("Username: ");
        String user = sc.nextLine();

        System.out.print("Password: ");
        String pass = sc.nextLine();

        if (!AuthService.login(user, pass)) {
            System.out.println("Invalid credentials!");
            return;
        }

        System.out.println("Login Successful!");

        Bank bank = new Bank();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Show Account");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Account No: ");
                    int accNo = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Balance: ");
                    double bal = sc.nextDouble();

                    bank.createAccount(accNo, name, bal);
                    break;

                case 2:
                    System.out.print("Account No: ");
                    accNo = sc.nextInt();

                    System.out.print("Amount: ");
                    double dep = sc.nextDouble();

                    bank.deposit(accNo, dep);
                    break;

                case 3:
                    System.out.print("Account No: ");
                    accNo = sc.nextInt();

                    System.out.print("Amount: ");
                    double wd = sc.nextDouble();

                    bank.withdraw(accNo, wd);
                    break;

                case 4:
                    System.out.print("Account No: ");
                    accNo = sc.nextInt();

                    bank.showAccount(accNo);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}