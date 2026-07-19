package Repository;

import domain.Transactions;

import java.util.*;

public class TransactionRepo {
    private static final Map<String,List<Transactions>> txByAccount = new HashMap<>();

    public static List<Transactions> findByAccount(String account) {
        return new ArrayList<>(txByAccount.getOrDefault(account, Collections.emptyList()));
    }

    public void add(Transactions transaction) {
        List<Transactions> list = txByAccount.computeIfAbsent(transaction.getAccountNumber(), k-> new ArrayList<>());
        list.add(transaction);
    }
}
