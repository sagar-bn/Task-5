import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Bank {
    static Map<Integer, Accounts> accounts = new HashMap<>();
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {

        int option = 0;
        do {
            System.out.println("------Welcome to Sagar Bank------");
            System.out.println("Press 1 to create Account:");
            System.out.println("Press 2 to Credit:");
            System.out.println("Press 3 to withdraw:");
            System.out.println("Press 4 to get details");
            System.out.println("Press 5 to Exit");
            System.out.print("Enter option: ");
            option = sc.nextInt();
            sc.nextLine();
            switch(option){
                case 1 -> createAccount();
                case 2 -> credit();
                case 3 -> withdraw();
                case 4 -> showAccountDetails();
                case 5 -> System.out.println("Thank you for banking!");
                default -> System.out.println("Enter valid option");
            }

        }
        while (option !=5);
    }
    static void createAccount() {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Age: ");
        int age = sc.nextInt();
        System.out.print("Enter Initial Balance: ");
        int balance = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Gender: ");
        String gender = sc.nextLine();
        System.out.print("Enter Address: ");
        String address = sc.nextLine();
        System.out.print("Enter Email: ");
        String email = sc.nextLine();
        System.out.print("Enter Mobile: ");
        String mobile = sc.nextLine();
        System.out.print("Set PIN: ");
        int pin = sc.nextInt();

        Accounts acc = new Accounts(accNo, name, age, balance, gender, address, email, mobile, pin);
        accounts.put(accNo, acc);
        System.out.println("Account Created Successfully!");
    }

    static void credit() {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        if (accounts.containsKey(accNo)) {
            Accounts acc = accounts.get(accNo);
            if (verifyPin(acc)) {
                System.out.print("Enter amount to credit: ");
                int amt = sc.nextInt();
                acc.setBalance(acc.getBalance() + amt);
                System.out.println("Amount credited! New balance: " + acc.getBalance());
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    static void withdraw() {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();
        if (accounts.containsKey(accNo)) {
            Accounts acc = accounts.get(accNo);
            if (verifyPin(acc)) {
                System.out.print("Enter amount to withdraw: ");
                int amt = sc.nextInt();
                if (amt <= acc.getBalance()) {
                    acc.setBalance(acc.getBalance() - amt);
                    System.out.println("Amount withdrawn! New balance: " + acc.getBalance());
                } else {
                    System.out.println("Insufficient funds!");
                }
            }
        } else {
            System.out.println("Account not found!");
        }
    }

    static boolean verifyPin(Accounts acc) {
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        if (pin == acc.getPin()) {
            return true;
        } else {
            System.out.println("Incorrect PIN!");
            return false;
        }
    }
    static void showAccountDetails() {
        System.out.print("Enter Account No: ");
        int accNo = sc.nextInt();

        if (accounts.containsKey(accNo)) {
            Accounts acc = accounts.get(accNo);
            if (verifyPin(acc)) {
                System.out.println("\n--- ACCOUNT DETAILS ---");
                System.out.println(acc);
            }
        } else {
            System.out.println("Account not found!");
        }
    }
}








