package javapractice;

public class SavingsAcoount extends BankAccount{

    int interestrate;

    SavingsAcoount(int accountNumber,String accountHoldername,int balance){
        super(accountNumber,accountHoldername,balance);
        //this.interestrate=interestrate;

    }
    @Override
    public void display(){
       super.display();

    }

    public int calculateIntrestrate(){
         return interestrate=( getBalance() * interestrate)/100;
    }


    public static void main(String[] args) {

        SavingsAcoount s1=new SavingsAcoount(1,"sushant",10000);
        s1.display();


        s1.setAccountNumber(12);
        System.out.println(s1.getBalance());
        System.out.println(s1.getaccountHoldername());
        System.out.println(s1.getaccountNumber());
    }
}
