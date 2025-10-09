import java.util.Scanner;

class qq2{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter area of rectangle is  ") ;
        int ar = sc.nextInt();
        System.out.println("enter breadth of rectangle is  ") ;
        int b = sc.nextInt();
        double l , pe ;
        l = ar / b ;
        pe = 2* (l+b);
        System.out.println("length of rectangle is  "+ l) ;
        System.out.println("peremeter of rectangle is  "+ pe) ;
    }
}