package lk.chamu.bcd.server;

import BankingApp.AccountPOA;
import BankingApp.InssuficientBalance;

import java.util.HashMap;

public class Accountimpl extends AccountPOA {

    private HashMap<String,Double> db = new  HashMap<>();

    public Accountimpl() {
        db.put("ACC001", 2000.0);
        db.put("ACC002", 1000.0);
        db.put("ACC003", 700.0);
        db.put("ACC004", 10000.0);
    }

    @Override
    public double getBalance(String accNo) {
        return db.get(accNo);
    }

    @Override
    public void deposit(String accNo, double amount) {
        Double currentBalance = db.get(accNo);
        db.put(accNo, currentBalance+ amount);

        System.out.println("Server Log: LKR"+amount+"Deposit to Account"+accNo);
    }

    @Override
    public void withdraw(String accNo, double amount) throws InssuficientBalance {
        Double currentBalance = db.get(amount);
        if(currentBalance < amount){
            throw new InssuficientBalance("Insufficient Balance");
        }

        db.put(accNo, currentBalance - amount);
        System.out.println("Server Log: LKR"+amount+"Withdraw from Account"+accNo);
    }
}
