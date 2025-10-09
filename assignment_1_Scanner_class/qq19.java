import java.util.Scanner;

class qq19{
    public static void main(String args[]){
        Scanner sc  =  new Scanner (System.in);
        System.out.println("enter sides of triangle  ");
        int s1 = sc.nextInt();
        int s2 = sc.nextInt();
        int s3 = sc.nextInt();
        if(s1==s2 && s2==s3)
        System.out.println("triangle is equilatral ");
        else if ((s1==s2)||(s2== s3)||( s1 == s3))
        System.out.println("triangle is isoscales triangle");
        else 
        System.out.println("triangle is scalen triangle");
    }}