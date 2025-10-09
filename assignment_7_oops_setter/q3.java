class Author{
    private int accountnNumber , balance ;
    private String holderName;
    public void setHolderName(String holderName){
        this.holderName=holderName;
    }
    public void setAccountNumber(int accountnNumber){
        this.accountnNumber=accountnNumber;
    }
    public void setBalance(int balance){
        this.balance=balance;
    }
    public void display(){
        System.out.println("holde name  : "+ holderName);
        System.out.println("account nuber   : "+ accountnNumber);
        System.out.println("balance  : "+ balance);
    }
}
class Test {
    public static void main(String args[]){
        Author obj = new Author();
        obj.setAccountNumber(3005475);
        obj.setBalance(2000);
        obj.setHolderName("mahimma thakur ");
        obj.display();
    }
}