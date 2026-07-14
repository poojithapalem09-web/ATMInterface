import java.util.*;
public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        double balance = 10000.0;
        int pin = 1234;
        System.out.println("  WELCOME TO ATM  ");

        System.out.println("Enter your 4-digit PIN: ");
        int enteredpin = sc.nextInt();

        if(enteredpin == pin){
            System.out.println("Login Successful");
            int choice;
            do {


            System.out.println("\n  ATM MENU  ");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");

            System.out.println("Enter your choice: ");


             choice = sc.nextInt();



                switch (choice) {


                    case 1:
                        System.out.printf("Your current balance is: ₹%.2f%n", balance);
                        break;

                    case 2:


                        System.out.print("Enter amount to deposit: ₹");
                        double deposit = sc.nextDouble();

                        balance = balance + deposit;

                        System.out.println("Deposit Successful!");
                        System.out.printf("Your Updated Balance is: ₹%.2f%n", balance);


                        break;

                    case 3:
                        System.out.print("Enter amount to withdraw: ₹");
                        double withdraw = sc.nextDouble();

                        if (withdraw <= balance) {

                            balance = balance - withdraw;

                            System.out.println("Withdrawal Successful!");
                            System.out.printf("Remaining Balance: ₹%.2f%n", balance);

                        } else {

                            System.out.println("Insufficient Balance!");

                        }

                        break;

                    case 4:
                        System.out.println("\n=================================");
                        System.out.println("Thank you for using our ATM.");
                        System.out.println("Have a Nice Day!");
                        System.out.println("=================================");
                        break;

                    default:

                    System.out.println("Invalid Choice!");
                }
            } while (choice !=4);

        } else {
            System.out.println("Incorrect PIN!");
        }



    }
}