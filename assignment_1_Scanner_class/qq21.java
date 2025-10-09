import java.util.Scanner;

class qq21{
    public static void main(String args[]){
        Scanner sc  =  new Scanner (System.in);
        System.out.println("enter all three angles of triangle ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if( (a+b+c)==180)
        System.out.println("it is triangle");
        else
        System.out.println("it is not triangle");
    }}