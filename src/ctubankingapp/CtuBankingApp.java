   /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ctubankingapp;

import java.util.Scanner;

public class CtuBankingApp {
    

/*if (password == 1337) {
  System.out.println("Correct code. The door is now open.");
} else {
  System.out.println("Wrong code. The door remains closed.");
}*/
    
    
    
    
    private static float accountBalance = 0.0F;
    
    
    
    public static void main(String[] args) {
        
        
        
        
        Scanner scanner = new Scanner(System.in);
        
        String username;
        int password;
        
        System.out.print("Enter Your Username: ");
        username = scanner.nextLine();
        System.out.print("Enter your Password: ");
        password = scanner.nextInt();
       
        
        
        while (true) {
            System.out.println("Welcome to CTU Online Bank");
            System.out.println("1. Display account details");
            System.out.println("2. Deposit funds");
            System.out.println("3. Save funds");
            System.out.println("4. Withdraw funds");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    displayAccountDetails();
                    break;
                case 2:
                    depositFunds(scanner);
                    break;
                case 3:
                    saveFunds(scanner);
                    break;
                case 4:
                    withdrawFunds(scanner);
                    break;
                case 5:
                    System.out.println("Thank you for using CTU Online Bank. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
            
            System.out.println();
        }
    }
    
    private static void displayAccountDetails() {
        System.out.println("Account Balance: R" + accountBalance);
    }
    
    private static void depositFunds(Scanner scanner) {
        System.out.print("Enter the amount to deposit: R");
        float amount = scanner.nextFloat();
        
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return;
        }
        
        accountBalance += amount;
        System.out.println("Deposit successful. New account balance: R" + accountBalance);
    }
    
    private static void saveFunds(Scanner scanner) {
        System.out.print("Enter the amount to save: R");
        float amount = scanner.nextFloat();
        
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return;
        }
        
        float interestRate;
        if (amount >= 100 && amount <= 500) {
            interestRate = 0.005F;
        } else if (amount >= 600 && amount <= 1000) {
            interestRate = 0.02F;
        } else if (amount > 1000) {
            interestRate = 0.05F;
        } else {
            System.out.println("Invalid amount. Please enter a value between R100 and R1000.");
            return;
        }
        
        System.out.print("Enter the savings duration in months: ");
        float duration = scanner.nextInt();
        
        if (duration <= 0) {
            System.out.println("Invalid duration. Please enter a positive value.");
            return;
        }
        
        float interestEarned = amount * interestRate * duration;
        accountBalance += amount + interestEarned;
        System.out.println("Savings successful. New account balance: R" + accountBalance);
    }
    
    private static void withdrawFunds(Scanner scanner) {
        System.out.print("Enter the amount to withdraw: R");
        float amount = scanner.nextFloat();
        
        if (amount <= 0) {
            System.out.println("Invalid amount. Please enter a positive value.");
            return;
        }
        
        if (amount > accountBalance) {
            System.out.println("Insufficient funds. Withdrawal amount exceeds account balance.");
            return;
        }
        
        accountBalance -= amount;
        System.out.println("Withdrawal successful. New account balance: R" + accountBalance);
    }
}
