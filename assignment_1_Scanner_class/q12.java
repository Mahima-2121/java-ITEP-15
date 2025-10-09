import java.util.Scanner;

class q12{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("plz enter number ");
        int num = sc.nextInt();
        int x =0;
        for (int y = 0 ;  y < 4 ; y++){
            x = (num%10)+x*10;
            num = num/10;
        }
        System.out.println("reversed num is"+x);}}