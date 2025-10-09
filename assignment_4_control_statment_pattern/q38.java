import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num ");
        int n = sc.nextInt();
        int  rev = 0,n2=n, sum =0 , i ;
        while (n > 1) {
            i = n %10 ;
            i = i*i*i;
            sum = i + sum ;
            n = n / 10 ;
            
        }
       if (sum == n2)
        System.out.print("number is armstrong  ");
        else
        System.out.print("number is not armstrong ");
    }
}