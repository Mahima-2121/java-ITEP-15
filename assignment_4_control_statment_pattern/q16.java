import java.util.Scanner;

class Test{
 public static void main(String args[]){
    System.out.println("enter the n ");
    Scanner sc = new Scanner(System.in);
    int  n = sc.nextInt();
    int a1 = -6 , a2 = -3 , d , i = 1;
    d = a2 - a1 ;
    while(i != n+1){
        System.out.print(a1+",");
        a1= a1+d;
        i++;
    }
 }
}