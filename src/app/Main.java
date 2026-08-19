package app;

import Service.BankService;
import Service.impl.BankServiceImpl;

import domain.Account;

import java.util.Scanner;

public class Main {
    private static String account;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Console Bank");
        BankService bankService = new BankServiceImpl();
        boolean running = true;
        while(running) {
            System.out.println("""
               1) Open Account
               2) Deposit
               3) Withdraw
               4) Transfer
               5) Account Statement
               6) List Accounts
               7) Search Accounts by customer Name
               0) Exit
            """);

            System.out.print("CHOOSE : ");
            String choice = sc.nextLine().trim();
            System.out.println("CHOICE : "+choice);

            switch (choice) {
                case "1" -> openAccount(sc, bankService);
                case "2" -> deposit(sc, bankService);
                case "3" -> withdraw(sc, bankService);
                case "4" -> transfer(sc, bankService);
                case "5" -> statements(sc, bankService);
                case "6" -> listAccounts(sc, bankService);
                case "7" -> searchAccounts(sc, bankService);
                case "0" -> running = false ;

            }
        }
    }

    private static void openAccount(Scanner sc, BankService bankService) {
        System.out.print("Customer Name : ");
        String name = sc.nextLine().trim();
        System.out.print("Customer email : ");
        String email = sc.nextLine().trim();
        System.out.print("Account type(SAVINGD/CURRENT) : ");
        String type = sc.nextLine().trim();
        System.out.print("Initial deposit(Optional, blank for 0) : " );
        String amountStr = sc.nextLine().trim();
        if(amountStr.isBlank()) amountStr ="0";
        double initial = Double.parseDouble(amountStr);
        String accountNumber = bankService.openAccount(name, email, type);

        if(initial > 0) {
            bankService.deposit(accountNumber, initial, "Initial Deposit");
        }
        System.out.println("Account Opened : " +accountNumber);

    }

    private static void deposit(Scanner sc, BankService bankService) {
        System.out.println("Account number : ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount : ");
//        double amount = sc.nextDouble();
        double amount = Double.parseDouble(sc.nextLine().trim());
        bankService.deposit(accountNumber, amount, "Deposit");
        System.out.println("Deposited.....");

    }

    private static void withdraw(Scanner sc, BankService bankService) {
        System.out.println("Account number : ");
        String accountNumber = sc.nextLine().trim();
        System.out.println("Amount : ");
//        double amount = sc.nextDouble();
        double amount = Double.parseDouble(sc.nextLine().trim());
        bankService.withdraw(accountNumber, amount, "Withdrawl");
        System.out.println("Withdrawn");
    }

    private static void transfer(Scanner sc, BankService bankService) {
        System.out.println("From Account : ");
        String from = sc.nextLine().trim();
        System.out.println("To Account : ");
        String to = sc.nextLine().trim();
        System.out.println("Amount : ");
        double amount = Double.parseDouble(sc.nextLine().trim());
        bankService.transfer(from, to, amount, "Transfer");
        System.out.println("Transfered");
    }

    private static void statements(Scanner sc, BankService bankService) {
        System.out.println("Account number : ");
        String accountNumber = sc.nextLine().trim();
        bankService.getStatement(accountNumber).forEach(t -> {
            System.out.println(t.getTimeStamps() + " | " + t.getType() + " | " + t.getAmount() + " | " + t.getNote());
        });
    }


    private static void searchAccounts(Scanner sc, BankService bankService) {
        System.out.println("Customer name contains : ");
        String q = sc.nextLine().trim();
        bankService.searchAccountByCustomerName(q).forEach(account ->
                System.out.println(account.getAccountNumber() + " | " + account.getAccountType() + " | " + account.getBalance()));
    }


    private static void listAccounts(Scanner sc, BankService bankService) {
        bankService.listAccounts().forEach(a -> {
            System.out.println(a.getAccountNumber() + " | " + a.getAccountType() + " | " + a.getBalance());
        });
    }

}
