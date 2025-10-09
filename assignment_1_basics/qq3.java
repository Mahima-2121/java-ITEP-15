import java.util.Scanner;

class qq3{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length of tiles   ") ;
        int lb = sc.nextInt();
        System.out.println("enter breath of tiles   ") ;
        int bb = sc.nextInt();
        System.out.println("enter length of rectangle   ") ;
        int lr = sc.nextInt();
        System.out.println("enter breath of rectangle   ") ;
        int br = sc.nextInt();
        double l ,ab , ar ;
        ab = lb*bb;
        ar = lr*br;
        l = ar/ab;
        System.out.println("tiles needed is  "+ l) ;
    }
}