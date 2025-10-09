import java.util.Scanner;

class qq5{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter length of rectangular plot   ") ;
        int lr = sc.nextInt();
        System.out.println("entwr cost   ") ;
        int co = sc.nextInt();
        System.out.println("entwr rate   ") ;
        int ra = sc.nextInt();
        double ar ,  pe , lb   ;
        ar = co/ ra;
        lb = ar / lr;
        pe = 2 * (lb + lr );
        
        System.out.println("area of rectangular park is  "+ ar) ;
        System.out.println("length of rectangular park is  "+ lb) ;
        System.out.println("peremeter of rectangular park is  "+ pe) ;
    }
    }
