package Service.impl;

import Repository.AccountRepo;
import Repository.CustomerRepo;
import Repository.TransactionRepo;
import Service.BankService;
import domain.Account;
import domain.Customer;
import domain.Transactions;
import domain.Type;
import exceptions.AccountNotFoundException;
import exceptions.InsufficientFundException;
import exceptions.ValidationException;
import util.Validation;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.UUID;
import java.util.stream.*;

public class BankServiceImpl implements BankService {

    private final AccountRepo accountRepo = new AccountRepo();
    private final TransactionRepo transactionRepo = new TransactionRepo();
    private final CustomerRepo customerRepo = new CustomerRepo();

    private final Validation<String> validateName = name ->{
        if(name == null || name.isBlank()) throw new ValidationException("Name required...");
    };

    private final Validation<String> validateEmail = email -> {
      if(email == null || !email.contains("@")) throw new ValidationException("Email is required / Type correct email(including '@', .com/.yahoo/.outlook) ...");
    };

    private final Validation<String> validateType = accountType ->{
        if((!accountType.equalsIgnoreCase("SAVINGS")) && !accountType.equalsIgnoreCase("CURRENT")) throw new ValidationException("Invalid account type. It must be SAVINGS or CURRENT.");
    };

    private final Validation<Double> validatePositiveamount = amount ->{
        if(amount == null || amount < 0) throw new ValidationException("Please enter a valid amount..");
    };

    @Override
    public String openAccount(String name, String email, String accountType) {
        validateName.validate((name));
        validateEmail.validate(email);
        validateType.validate(accountType);

        String customerId = UUID.randomUUID().toString();

        Customer c = new Customer(customerId, name, email);
        customerRepo.save(c);
        // String accountNumber = UUID.randomUUID().toString();
        String accountNumber = getAccountNumber();

        // save
        Account account = new Account(accountNumber, customerId, 0.0, accountType);
        AccountRepo.save(account);
        return accountNumber;


    }

    private String getAccountNumber() {
        int size = accountRepo.findAll().size() + 1;
        // String accountNumber = String.format("AC%06d",size);
        return String.format("AC%06d",size);
    }

    @Override
    public List<Account> listAccounts() {
        return accountRepo.findAll().stream()
                .sorted(Comparator.comparing(Account::getAccountNumber))
                .collect(Collectors.toList());

    }

    @Override
    public void deposit(String accountNumber, double amount, String note) {
        validatePositiveamount.validate(amount);
        Account account = accountRepo.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found : "+accountNumber));
        account.setBalance(account.getBalance() + amount);
        // as a transaction dikhana hai , first deposit ko bhi
        Transactions transaction = new Transactions(account.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.Deposit);
        transactionRepo.add(transaction);



    }

    @Override
    public void withdraw(String accountNumber, double amount, String note) {
        validatePositiveamount.validate(amount);
        Account account = accountRepo.findByNumber(accountNumber)
                .orElseThrow(() -> new AccountNotFoundException("Account not found : "+accountNumber));
        if(account.getBalance() < amount) {
            throw new InsufficientFundException("Insufficient bank balance");
        }
        account.setBalance(account.getBalance() - amount);
        Transactions transaction = new Transactions(account.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.Withdraw);
        transactionRepo.add(transaction);
    }

    @Override
    public void transfer(String fromAcc, String toAcc, double amount, String note) {
        validatePositiveamount.validate(amount);
        if(fromAcc.equals(toAcc))
            throw new ValidationException("you cannot transfer to your own account");

        Account from = accountRepo.findByNumber(fromAcc)
                .orElseThrow(() -> new AccountNotFoundException("Account not found " +fromAcc));

        Account to = accountRepo.findByNumber(toAcc)
                .orElseThrow(() -> new AccountNotFoundException("Account not found " +toAcc));

        if(from.getBalance() < amount) {
            throw new InsufficientFundException("Insufficient bank balance");
        }

        from.setBalance(from.getBalance() - amount);
        to.setBalance(to.getBalance() + amount);

        Transactions fromTransaction = new Transactions(from.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.Transaction_out);
        transactionRepo.add(fromTransaction);

        Transactions toTransaction = new Transactions(to.getAccountNumber(), amount, UUID.randomUUID().toString(), note, LocalDateTime.now(), Type.Transaction_IN);
        transactionRepo.add(toTransaction);
    }

    @Override
    public List<Transactions> getStatement(String account) {
        return TransactionRepo.findByAccount(account).stream()
                .sorted(Comparator.comparing(Transactions::getTimeStamps))
                .collect(Collectors.toList());
    }

    @Override
    public List<Account> searchAccountByCustomerName(String q) {
        String query = (q == null) ? "" : q.toLowerCase();
//        List<Account> result = new ArrayList<>() ;
//        for(Customer c : CustomerRepo.findAll()){
//            if(c.getName().toLowerCase().contains(query)) {
//                result.addAll(accountRepo.findByCustomerId(c.getId())); //addAll , saari ki saari list isme add ho jayegi

//            }
//            result.sort(Comparator.comparing(Account::getAccountNumber));

            return CustomerRepo.findAll().stream()
                    .filter(c -> c.getName().toLowerCase().contains(query))
                    .flatMap(c -> accountRepo.findByCustomerId(c.getId()).stream())
                    .sorted(Comparator.comparing(Account::getAccountNumber))
                    .collect(Collectors.toList());
//            return result ;
        }


    }
