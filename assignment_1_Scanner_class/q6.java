import java.util.Scanner;

class q6{
    public static void main(String args []){
        int a,b;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num ");
        a = sc.nextInt();
        b = (a < 0 )? -a : a ;
        System.out.println("absolute value is "+b);
    }}