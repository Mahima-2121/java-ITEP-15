import java.util.Scanner;

class q15{
    public static  void main(String args[]){
        double tax;
        Scanner sc = new Scanner (System.in);
        int cp = sc.nextInt();
        if(cp >= 50000){
            tax = (double)cp*0.05;
            System.out.println("you have to pay 5% tex which is "+tax);
        }
        else if (cp > 50000 && cp <= 100000 ){
            tax = (double)cp*0.10;
            System.out.println("you have to pay 10% tex which is "+tax);
        }
        else 
        {
            tax = (double)cp*0.15;
            System.out.println("you have to pay 15% tex which is "+tax);
        }
    }
}