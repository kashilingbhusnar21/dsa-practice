package javapractice;

public class BankAccount {

    private int accountNumber;
    private String accountHoldername;
    private int balance ;

    BankAccount(int accountNumber,String accountHoldername,int balance){
        this.accountNumber=accountNumber;
        this.accountHoldername=accountHoldername;
        this.balance=balance;


    }

    public int getaccountNumber(){
        return accountNumber;
    }

    public int getBalance(){
        return balance;

    }

    public void setAccountNumber( int accountNumber){
        this.accountNumber=accountNumber;
    }

    public String  getaccountHoldername(){
        return accountHoldername;
    }

    public void deposite(int  amount){
        if(amount > 0){
           balance=balance + amount;
        }else{
            System.out.println(" amount must be greter than 0 ");
        }
    }

    public void withDraw(int amount ){
        if (amount > 0 ){
            balance=balance-amount;

        }else{
            System.out.println(" amount min grter than the 0 ");
        }

    }

    public void display(){
        System.out.println(
                        "accountNumber : "+ accountNumber +
                        " |  accountHoldername :  "+ accountHoldername +
                        " |  balance : "+ balance
        );
    }


}
