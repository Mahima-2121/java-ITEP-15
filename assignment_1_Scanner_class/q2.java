import java.util.Scanner;

class q2{
    public static void main(String args []){
        double n , rate = 100 , amount ;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of units you want ");
        n = sc.nextDouble();
        amount=rate*n;
        if(amount>1000){
            amount=amount*0.9;
        System.out.println("Total amount you have to pay is "+amount);
        }
        else
        System.out.println("Total ampunt you have to pay is "+amount);
    }
}