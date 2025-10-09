import java.util.Scanner;

class qq26{
    public static void main(String args []){
        int a,b,c,d,e;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your marks : maths");
        a = sc.nextInt();
        System.out.println("enter your marks : physic ");
        e = sc.nextInt();
        System.out.println("enter your marks : chemistry ");
        d = sc.nextInt();
        System.out.println("enter your marks : biology");
        c = sc.nextInt();
        System.out.println("enter your marks : computer");
        b = sc.nextInt();
        int percent = (a+b+c+d+e)/5;
        System.out.println("your percent is "+percent);
        if(percent < 40)
        System.out.println("F");
        else if(percent >= 40 && percent <= 60)
        System.out.println("E");
        else if(percent >= 60 && percent <= 70)
        System.out.println("D");
        else if(percent >= 70 && percent <= 80)
        System.out.println("C");
        else if(percent >= 80 && percent <= 90)
        System.out.println("B");
        else 
        System.out.println("A");
    }}