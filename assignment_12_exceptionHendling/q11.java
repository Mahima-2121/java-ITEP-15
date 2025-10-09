/*1. Banking System – Insufficient Balance

You are building a banking system. A user tries to withdraw more money than available in their account.

Which exception would you throw?

Will you use a checked or unchecked exception? Why?

Write a custom exception InsufficientBalanceException.
*/

class InsufficientBalanceException extends Exception{
   public  InsufficientBalanceException (String msg){
          super(msg);
   }
}

class Bank {
    private int balance ;

    public Bank(int balance){
        this.balance = balance ;
    }
    public double getBalance (){
          return balance ; 
    }
    public void withdraw(int amount )throws InsufficientBalanceException{
             if (amount > balance){
                throw new InsufficientBalanceException("insufficient balance ");
             }
             else {
                balance = balance - amount ;
                System.out.println("withdraweal complet...curretnt balace "+getBalance());
             }
    }



}

class Test{
    public static void main(String args[]){
        try{
        Bank c1 = new Bank(3000);
        c1.withdraw(2000);
        c1.withdraw(2000);
        }
        catch(InsufficientBalanceException io){
            io.printStackTrace();
        }
        
    }
}