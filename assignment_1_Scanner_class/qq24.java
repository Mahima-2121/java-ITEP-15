import java.util.Scanner;

class qq24{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter ammount ");
        int amount = sc.nextInt();
        int a = amount / 2000;
        amount = amount - (a*2000);
        int b = amount / 500 ;
        amount = amount - (b*500);
        int c = amount / 200 ;
        amount = amount - (c*200);
        int d = amount / 100 ;
        amount = amount - (d*100);
        int e = amount / 50 ;
        amount = amount -(e*50);
        int f = amount / 10 ;
        System.out.println("number of 2000 notes is "+a);
        System.out.println("number of 500 notes is "+b);
        System.out.println("number of 200 notes is "+c);
        System.out.println("number of 100 notes is "+d);
        System.out.println("number of 50 notes is "+e);
        System.out.println("number of 2000 notes is "+f);
            }
}