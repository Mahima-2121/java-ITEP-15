/*Problem 4: Banking System 

Abstract class BankAccount:

accountNumber, balance fields

abstract methods: deposit(), withdraw()

concrete method showBalance()

Subclasses:

SavingsAccount (cannot withdraw below ₹1000)

CurrentAccount (no min balance required)

Interface LoanEligible with method checkLoanEligibility().

Only SavingsAccount is loan eligible.*/


interface LoanEligible{
    public void checkLoanEligibility();
}

abstract class BankAccount {
    private int accountNumber;
    private int balance ; 

    public BankAccount(int accountNumber , int balance ){
        this.accountNumber = accountNumber ;
        this.balance = balance ;
    }

    public int getAccountNumber(){
        return this.accountNumber;
    }

    public int getBalance(){
        return this.balance;
    }
    public void setBalance(int balance){
        this.balance = balance ;
    }

    abstract public void deposit( int depositAmount);

    abstract public void withdraw( int withdrawAmount);

    public void showBalance(){
        System.out.println("your current balance is  "+  getBalance());
    }
}
class SavingsAccount extends BankAccount implements LoanEligible {
    private int depositAmount;
    private int withdrawAmount ; 
    public SavingsAccount (int accountNumber , int balance ){
        super(accountNumber , balance);
    }
    public void deposit( int depositAmount ){
        this.depositAmount = depositAmount ;
        setBalance(this.getBalance() + this.depositAmount) ;
        System.out.println("succesfully deposited "+ depositAmount + " to your account "); 
        showBalance();
    }

    public void withdraw( int withdrawAmount){
        this.withdrawAmount = withdrawAmount ;
        if(this.getBalance()>1000){
        setBalance(this.getBalance()- this.withdrawAmount);
        System.out.println("succesfully withraw..."+ withdrawAmount+ " account balance is  "+this.getBalance());
        }
        else
        System.out.println("insuffecent balance ");
        showBalance();
    }

    public void checkLoanEligibility(){
        if(getBalance()>80000)
        System.out.println("you are eligible to get loan ");
        else 
        System.out.println("not elegible to get loan ");
    }
    
}
class CurrentAccount extends BankAccount{
    private int depositAmount;
    private int withdrawAmount ;

    public CurrentAccount(int accountNumber , int balance ){
        super(accountNumber , balance );
    }

    public void withdraw(int withdrawAmount){
        this.withdrawAmount = withdrawAmount ;
        if (withdrawAmount > getBalance ())
        System.out.println("insuficent balance ");
        else 
        setBalance(getBalance() - withdrawAmount);
        System.out.println("succesfully withraw..."+ withdrawAmount+ " account balance is  "+getBalance());
    }

    public void deposit(int depositAmount){
        this.depositAmount = depositAmount ;
        setBalance(getBalance() + depositAmount );
        System.out.println("succesfully deposited "+ depositAmount + " to your account "); 
        showBalance();
    }
}

class Test {
    public static void main(String args[]){
        SavingsAccount p1 = new SavingsAccount (22111 , 40000 );
        p1.deposit(200 );
        p1.withdraw(40100);
        p1.withdraw(300);
        CurrentAccount p2 =  new CurrentAccount (22333 , 50000 );
        p2.deposit(5000);
        p2.withdraw(500000);
    }
}

