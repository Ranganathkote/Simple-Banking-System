import java.util.HashMap;
public class Bank{
    private final HashMap<Integer, Account> accounts;
    private int nextAccountNumber;
    public Bank(){
        accounts=new HashMap<>();
        nextAccountNumber=1001;
    }
    public Account createAccount(String name,int pin){
        int accountNumber= nextAccountNumber++;
        Account newAccount=new Account(accountNumber, name, pin);
        accounts.put(accountNumber, newAccount);
        System.out.println("Account created successfully. AccountNumber: "+accountNumber);
        return newAccount;
    }
    public Account getAccount(int accountNumber){
        return accounts.get(accountNumber);
    }
    public Account loginAccount(int accountNumber, int pin){
        Account acc= accounts.get(accountNumber);
        if(acc!=null && acc.validatePin(pin)){
            System.out.println("Login successful.Welcome"+acc.getName());
            return acc;
        }
        else{
            if(acc==null){
                System.out.println("Inavalid Account Number.");
            }
            else{
                System.out.println("Invalid PIN.");
            }
            return null;
        }
    }
    public void transferMoney(int fromAccNumber, int toAccNumber,double amount){
        Account fromAcc=accounts.get(fromAccNumber);
        Account toAcc=accounts.get(toAccNumber);
        if(fromAcc==null){
            System.out.println("Sender Account Not Found.");
            return;
        }
        if(toAcc==null){
            System.out.println("Receiver Account Not Found.");
            return;
        }
        if(fromAcc.getBalance()>=amount &&amount>0){
            fromAcc.withdraw(amount);
            toAcc.deposit(amount);
            fromAcc.showTransactionHistory();
            toAcc.showTransactionHistory();
            System.out.println("Transfer Successfull.");
        }
        else{
            System.out.println("Insufficient balance!");
        }
    }
    public void showAllAccount(){
        for(Account acc:accounts.values()){
            System.out.println("Account Number: "+acc.getAccountNumber()+
            " ,Name: "+acc.getName()+" ,Balance: "+acc.getBalance());
        }
    }
}