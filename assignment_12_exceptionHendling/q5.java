/*5. Multiple Catch Blocks

👉 Take two integers and perform division. Handle both ArithmeticException and InputMismatchException separately.
*/
import java.util.Scanner ;
import java.util.InputMismatchException;
class Test{
  public static void main (String args[]){
    Scanner sc = new Scanner (System.in);
    try{
    System.out.println("enter 1st num ");
    int x = sc.nextInt();
    System.out.println("enter 2nd num ");
    int y = sc.nextInt();
    System.out.println("result : " + x/y );
    }
    catch(InputMismatchException e){
        System.out.println("only integer value allowed... ");
         System.out.println(e);
    }
    catch(ArithmeticException e){
        System.out.println("can not devide by zero...");
        System.out.println(e);    }
  }
}