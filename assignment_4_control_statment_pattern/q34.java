import java.util.Scanner;

class Test{
    public static void main(String args[]){
        Scanner sc =  new Scanner(System.in);
        System.out.print("enter number ");
        int n = sc.nextInt();
        int sum = 0 , i = 1 ;
        for (i = 1 ; i < n ; i++){
            if(n % i == 0){
                sum = sum + i;
            }
        }
        if(sum == n )
        System.out.print("number is perfect num ");
        else 
        System.out.print("number is not  perfect num ");
    }
} 