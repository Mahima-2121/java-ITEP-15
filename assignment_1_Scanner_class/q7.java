import java.util.Scanner;

class q7{
    public static void main(String args []){
        int n,x;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number of class you attend  ");
        x = sc.nextInt();
        System.out.println("enter a number of class   ");
        n = sc.nextInt();
        double percent = ((double)x/n)*100;
        if(percent > 75 ){
        System.out.println("you are allow to sit in exam ");
        System.out.println("your attendance percentage is "+ percent);
        }
        else {
        System.out.println("you are not allow to sit in exam ");
        System.out.println("your attendance percentage is "+ percent);
        }
    }}