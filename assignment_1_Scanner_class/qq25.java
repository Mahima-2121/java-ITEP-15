import java.util.Scanner;

class qq25{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int cp , sp , q ;
        System.out.println("enter the value of cost prise ");
        cp = sc.nextInt();
        System.out.println("enter the value of saleing prise ");
        sp = sc.nextInt();
        q = sp - cp ;
        if (q>0){
            double profit =(double) (q);
            System.out.println("you obtain total profit of "+profit);
        }
        else {
            q = q*(-1);
            double loss = (double) ( q );
            System.out.println("you obtain total loss of "+loss);
        }
    }
}