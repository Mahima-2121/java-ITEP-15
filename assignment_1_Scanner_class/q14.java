import java.util.Scanner;

class q14{
    public static void main(String args []){
        int percent;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter percent");
        percent = sc.nextInt();
        if(percent < 60)
        System.out.println("D");
        else if(percent >= 60 && percent <= 80)
        System.out.println("C");
        else if(percent >= 80 && percent <= 90)
        System.out.println("B");
        else 
        System.out.println("A");
    }}