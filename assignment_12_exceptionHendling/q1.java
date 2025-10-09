/*1. Divide by Zero Exception

👉 Write a program that takes two numbers from the user and divides them. Handle the case where the second number is zero.

// Expected
Enter first number: 10
Enter second number: 0
java.lang.ArithmeticException caught: / by zero*/

class Divide{
    private int x ; 
    private int y ; 

    public Divide(int x , int y ){
        this.x = x ;
        this.y = y ;
    }
   
    public void devide(){
       try{
        int result = x/y ;
        System.out.println("result : " + result);
       }

       catch(ArithmeticException e ){
        System.out.println("can not devide by zero...");
       }
    }
}
class Test {
    public static void main (String args[]){
        Divide d = new Divide(2,0);
         d.devide();
    }
}