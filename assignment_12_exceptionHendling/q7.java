/*7. Custom Exception

👉 Create your own exception InvalidAgeException. If age < 18, throw the exception.

class InvalidAgeException extends Exception {
    InvalidAgeException(String msg) {
        super(msg);
    }
}


Test in main:

if(age < 18) throw new InvalidAgeException("Not eligible for voting");*/
import java.util.Scanner ;
class InvalidAgeException extends Exception{
    public InvalidAgeException(String msg){
        super(msg);
    }
}

class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter your age");
        int x = sc.nextInt();
        try{
            if (x<18)
            throw new InvalidAgeException("less then 18... ");
            else 
            System.out.println("you can vote...");
        }
        catch(InvalidAgeException e){
                e.printStackTrace();
        }
    }
}