package Service;

import domain.Account;
import domain.Transactions;

import java.util.List;

public interface BankService {
    String openAccount(String name, String email, String accountType);

    List<Account> listAccounts();

    void deposit(String accountNumber, double amount, String note);

    void withdraw(String accountNumber, double amount, String withdrawl);

    void transfer(String from, String to, double amount, String transfer);

    List<Transactions> getStatement(String account);


    List<Account> searchAccountByCustomerName(String q);
}

