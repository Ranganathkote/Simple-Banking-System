import java.util.ArrayList;
import java.util.List;
public class Account{
    private final int accountNumber;
    private final String name;
    private final int pin;
    private double balance;
    private final List<Transaction> transactionHistory;
    public Account(int accountNumber,String name,int pin){
        this.accountNumber=accountNumber;
        this.name=name;
        this.balance=0.0;
        this.pin=pin;
        this.transactionHistory=new ArrayList<>();
    }
    public int getAccountNumber(){
        return accountNumber;
    }
    public String getName(){
        return name;
    }
    public double getBalance(){
        return balance;
    }
    public boolean validatePin(int enteredPin){
        return this.pin==enteredPin;
    }
    public void deposit(double amount){
        if(amount>0){
            balance+=amount;
            Transaction t=new Transaction("Deposit", amount);
            transactionHistory.add(t);
            System.out.println("Amount Deposited successfully.");
        }
        else{
            System.out.println("Invalid deposit amount.");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount<balance){
            balance-=amount;
            Transaction t=new Transaction("Withdraw", amount);
            transactionHistory.add(t);
            System.out.println("Amount withdrawn successfully");
        }
        else{
            if(amount<0){
                System.out.println("Invalid amount!");
            }
            else{
                System.out.println("Insufficient balance!");
            }
        }
    }
    public void showTransactionHistory(){
        if(transactionHistory.isEmpty()){
            System.out.println("No Transactions yet.");
        }
        else{
            for(Transaction t:transactionHistory){
                System.out.println(t);
            }
        }
    }
}