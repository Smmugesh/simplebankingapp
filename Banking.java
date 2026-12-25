import java.util.Scanner;

public class Banking {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int accountNum;
        double balance;
        int choice = 0;

        
        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.print("Enter account number: ");
        accountNum  = sc.nextInt();

        System.out.print("Enter initial balance: ");
        balance = sc.nextDouble();

        System.out.println("\nWelcome " + name);
        System.out.println("Account created successfully!");

        while (choice != 5) {

            System.out.println("\n===== BANKING APP =====");
            System.out.println("1. Account Details");
            System.out.println("2. Check Balance");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

           
            if (choice == 1) {

                System.out.println("\n--- Account Details ---");
                System.out.println("Name: " + name);
                System.out.println("Account Number: " + accountNum);
                System.out.println("Balance: Rs." + balance);

            }

            
            else if (choice == 2) {

                System.out.println("\n--- Balance Details ---");
                System.out.println("Account Holder: " + name);
                System.out.println("Account Number: " + accountNum);
                System.out.println("Available Balance: Rs." + balance);

            }

            
            else if (choice == 3) {

                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();

                if (amount > 0) {

                    balance = balance + amount;

                    System.out.println("Deposit Successful!");
                    System.out.println("New Balance: Rs." + balance);

                } else {

                    System.out.println("Invalid amount!");

                }
            }

            
            else if (choice == 4) {

                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();

                if (amount <= 0) {

                    System.out.println("Invalid amount!");

                }
                else if (amount > balance) {

                    System.out.println("Insufficient Balance!");

                }
                else {

                    balance = balance - amount;

                    System.out.println("Withdrawal Successful!");
                    System.out.println("Remaining Balance: Rs." + balance);

                }
            }

            else if (choice == 5) {

                System.out.println("\nThank you " + name);
                System.out.println("Banking App Closed!");

            }

            
            else {

                System.out.println("Invalid choice! Please enter 1 to 5.");

            }
        }

        sc.close();
    }
}