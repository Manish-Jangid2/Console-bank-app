package Repository;

import domain.Account;
import domain.Customer;

import java.util.*;

public class AccountRepo {

    public static final Map<String, Account> accountsByNumber = new HashMap<>();
    public static void save(Account account) {
        accountsByNumber.put(account.getAccountNumber(), account);
    }

    public List<Account> findAll() {
        return new ArrayList<>(accountsByNumber.values());
    }

    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(accountsByNumber.get(accountNumber));
    }

    public List<Account> findByCustomerId(String customerId) {
        List<Account> result = new ArrayList<>() ;
        for(Account a : accountsByNumber.values()) {
            if (a.getCustomerId().equals(customerId)) {
                result.add(a);
            }
            return result;
        }
    }
}
