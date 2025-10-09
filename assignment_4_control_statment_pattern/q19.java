import java.util.Scanner;

class Test{
    public static void main(String args[]){
        System.out.print("enter n ");
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        double i=1, sum = 0 ;
        while (i != (n+1)){
            double x = 1 / i;
            System.out.print("1/"+i+"+ ");
             sum = sum + x ;
             i++;
        }
        System.out.println(" sum = "+sum);
    }
}