/*4. E-commerce Discount Calculation

Suppose you are dividing total amount by quantity to get per item price. If quantity = 0, what happens?

Which exception will occur?

How will you ensure the program continues and doesn’t stop execution?
*/
import java.util.Scanner ;
class NotZero extends Exception {
    public NotZero(String msg ){
        super(msg);
    }
}
class Calculate {
    private String name ;
    private int qunatity ;
    private double rate ;
    private double amount ;

    public Calculate(String name , double amount , int qunatity){
        this.name = name ;
        this.amount = amount ;
        this.qunatity = qunatity ;
    }  

    public void setQuantity (int qunatity ){
        this.qunatity =qunatity ;
    }
    
    public int getQuantity(){
        return  qunatity;
    }

    public String getName (){
        return name ;
    }
    
    public void display() throws NotZero {
        if(getQuantity() == 0 ) throw new NotZero("can not we zero ") ;
        else 
       System.out.println("rate of the " +getName()+"  is : "+ (amount / qunatity));
    }

    
}

class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        
        Calculate p1 = new Calculate("pen" , 100 , 0 ) ;
        try{
        p1.display();
        }
        catch(NotZero e){
            while ((p1.getQuantity()) !=  0 ){
            System.out.println("invelid quantity plez enter again ");
            int x = sc.nextInt();
            p1.setQuantity(x);
            }
            p1.display();
        }
    }
}