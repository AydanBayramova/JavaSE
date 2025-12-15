package consoleBankProject;

import java.util.Scanner;

public class Main {

    private static Account[] accounts = new Account[100];
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean isRunning = true;

        while (isRunning) {
            System.out.println("\n--- BANK MENU ---");
            System.out.println("1. Create account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Special Action (Interest/Bonus/Fee)");
            System.out.println("5. Show Info");
            System.out.println("0. Exit");
            System.out.print("Seçim edin: ");

            int choice = scanner.nextInt();


            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    specialAction();
                    break;
                case 5:
                    showInfo();
                    break;
                case 0:
                    System.out.println("Proqramdan istifadə etdiyiniz üçün təşəkkürlər. Sağ olun!");
                    isRunning = false;
                    break;
                default:
                    System.out.println("Yanlış seçim!");
            }
        }
    }


    private static void createAccount() {

        int emptyIndex = -1;
        for (int i = 0; i < accounts.length; i++) {
            if (accounts[i] == null) {
                emptyIndex = i;
                break;
            }
        }

        if (emptyIndex == -1) {
            System.out.println("Sistemdə yer yoxdur (Massiv doludur)!");
            return;
        }

        System.out.print("Enter Account Number: ");
        String accNum = scanner.next();
        System.out.print("Enter Owner Name: ");
        String name = scanner.next();
        System.out.print("Enter Balance: ");
        double balance = scanner.nextDouble();

        System.out.println("Type: 1-Loan, 2-Deposit, 3-Mortgage");
        int type = scanner.nextInt();

        Account newAccount = null;
        if (type == 1) {
            newAccount = new LoanAccount(accNum, name, balance);
        } else if (type == 2) {
            newAccount = new DepositAccount(accNum, name, balance);
        } else if (type == 3) {
            newAccount = new MortgageAccount(accNum, name, balance);
        } else {
            System.out.println("Yanlış hesab növü!");
            return;
        }


        accounts[emptyIndex] = newAccount;
        System.out.println("Account created successfully.");
    }


    private static void deposit() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.next();

        Account account = findAccount(accNum);

        if (account != null) {
            System.out.println("Enter the amount: ");
            double amount = scanner.nextDouble();
            account.deposit(amount);
            System.out.println("Your amount updated successfully: " + account.getBalance());
        } else {
            System.out.println("Cannot find your account number: " + accNum);
        }
    }


    private static void withdraw() {
        System.out.print("Enter Account Number: ");
        String accNum = scanner.next();

        Account account = findAccount(accNum);

        if (account != null) {
            System.out.println("Enter the amount: ");
            double amount = scanner.nextDouble();
            account.withdraw(amount);
            System.out.println("Current balance: " + account.getBalance());
        } else {
            System.out.println("Cannot find your account number: " + accNum);
        }
    }


    private static void specialAction() {
        System.out.print("Enter Account Number for Special Action: ");
        String searchNum = scanner.next();

        Account account = findAccount(searchNum);

        if (account != null) {
            if (account instanceof LoanAccount) {
                ((LoanAccount) account).chargeInterest();
                System.out.println("Loan Account: Interest charged.");
            } else if (account instanceof DepositAccount) {
                ((DepositAccount) account).addMonthlyBonus();
                System.out.println("Deposit Account: Bonus added.");
            } else if (account instanceof MortgageAccount) {
                ((MortgageAccount) account).addMonthlyFee();
                System.out.println("Mortgage Account: Fee added.");
            }
        } else {
            System.out.println("Hesab tapılmadı!");
        }
    }


    private static void showInfo() {
        System.out.print("Məlumatına baxmaq istədiyiniz hesab nömrəsini yazın: ");
        String infoAccNum = scanner.next();
        Account account = findAccount(infoAccNum);
        if (account != null) {
            System.out.println("\n--- HESAB MƏLUMATLARI ---");
            System.out.println(account);
        } else {
            System.out.println("Axtardığınız hesab tapılmadı!");
        }
    }


    private static Account findAccount(String accountNumber) {
        for (int i = 0; i < accounts.length; i++) {

            if (accounts[i] != null && accounts[i].getAccountNumber().equals(accountNumber)) {
                return accounts[i];
            }
        }
        return null;
    }
}