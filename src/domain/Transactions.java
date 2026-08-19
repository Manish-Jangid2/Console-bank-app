package domain;

import java.time.LocalDateTime;

public class Transactions {
    private String id ;
    private String accountNumber ;
    private double amount ;
    private Type type ;
    private LocalDateTime timeStamps ;
    private String note ;

    public Transactions(String id, String accountNumber, double amount, LocalDateTime timeStamps, String note) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.timeStamps = timeStamps;
        this.note = note;
    }

    public Transactions(String accountNumber, double amount, String string, String note, LocalDateTime now, Type type) {
        this.id = string;
        this.accountNumber = accountNumber;
        this.amount = amount;
        this.note = note;
        this.timeStamps = now;
        this.type = type;
    }
    

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Type getType() {
        return type;
    }

    public void setType(Type type) {
        this.type = type;
    }

    public LocalDateTime getTimeStamps() {
        return timeStamps;
    }

    public void setTimeStamps(LocalDateTime timeStamps) {
        this.timeStamps = timeStamps;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
