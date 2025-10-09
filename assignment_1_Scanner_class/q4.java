import java.util.Scanner;

class q4{
    public static void main(String args []){
        int a,b,c,d,e;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your marks : maths");
        a = sc.nextInt();
        System.out.println("enter your marks : physic ");
        e = sc.nextInt();
        System.out.println("enter your marks : chemistry ");
        d = sc.nextInt();
        System.out.println("enter your marks : englis");
        c = sc.nextInt();
        System.out.println("enter your marks : hindi");
        b = sc.nextInt();
        int percent = (a+b+c+d+e)/5;
        System.out.println("your percent is "+percent);
        if(percent < 25)
        System.out.println("F");
        else if(percent > 25 && percent < 45)
        System.out.println("E");
        else if(percent > 45 && percent < 50)
        System.out.println("D");
        else if(percent > 50 && percent < 60)
        System.out.println("C");
        else if(percent > 60 && percent < 80)
        System.out.println("B");
        else 
        System.out.println("A");
    }}