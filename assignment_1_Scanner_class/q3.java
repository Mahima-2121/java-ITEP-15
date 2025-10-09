import java.util.Scanner;

class q3{
    public static void main(String args []){
        double n , rate = 100 , amount ,y ;
        Scanner sc = new Scanner(System.in);
        System.out.println("what is your salary");
        n = sc.nextInt();
        System.out.println("from how much year you are doing job ");
        y = sc.nextInt();
        y = 2025 - y ;
        if(y > 5 ){
            n = n+(n*0.05);
            System.out.println("congratulation your bones is "+(n));
        }
        else
        System.out.println("sry your are not eligible for bones ");
    }}