import java.util.Scanner;

class qq7{
 public static void main(String args[]){
    Scanner sc = new Scanner (System.in);
        System.out.println("enter num1 : ");
        int a = sc.nextInt();
        System.out.println("enter num2 : ");
        int b = sc.nextInt();
        System.out.println("enter num3 : ");
        int c = sc.nextInt();
        if(a > b && a > c)
        System.out.println(" num1 is geater ");
        else if (b > c )
        System.out.println(" num2 is geater ");
         else 
        System.out.println(" num3 is geater ");
 }
}