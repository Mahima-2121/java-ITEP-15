import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num ");
        int n = sc.nextInt();
        int  rev = 0,n2=n;
        while (n > 1) {
            rev =(rev * 10) + (n % 10) ;
            n = n / 10 ;

        }
       if (rev == n2)
        System.out.print("number is pelindrom ");
        else
        System.out.print("number is not pelindrom ");
    }
}