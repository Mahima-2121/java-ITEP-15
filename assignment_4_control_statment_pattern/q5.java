import java.util.Scanner;

class TestClass{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int fact;
        System.out.println(" enter  number for factorial ");
        int n = sc.nextInt();
        fact = 1 ; 
        for (int i= 1 ; i<=n;i++){
            fact =  fact * i ;
               
        }
        System.out.println(fact );
    }
}