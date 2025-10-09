import java.util.Scanner;

class qq17{
    public static void main(String args[]){
        Scanner sc  =  new Scanner (System.in);
        System.out.println("enter the number ");
        int i = sc.nextInt();
        if (i<0)
        System.out.println("number is -ve");
        else if (i>0)
        System.out.println("number is +ve");
        else
        System.out.println("number is zero");
    }
}