/*2. InputMismatchException

👉 Ask the user to enter an integer. If the user enters text instead, catch the exception.

// Expected
Enter an integer: abc
java.util.InputMismatchException caught*/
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
  }
}