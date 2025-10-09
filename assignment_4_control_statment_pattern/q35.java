import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter a num ");
        int n = sc.nextInt();
        int count = 0 , i;
        while( n != 0 ){
            n = n / 10 ;
            count++;
        }
        System.out.print("number of digits "+count);
    }
}