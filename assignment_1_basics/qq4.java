import java.util.Scanner;

class qq4{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length of rectangular plot   ") ;
        int lr = sc.nextInt();
        System.out.println("enter breath of rectangulae plot   ") ;
        int br = sc.nextInt();
        System.out.println("entwr rate   ") ;
        int ra = sc.nextInt();
        double l ,ab , ar , co ;
        ar = lr*br;
        co =ar*ra;
        System.out.println("tiles needed is  "+ co) ;
    }
}