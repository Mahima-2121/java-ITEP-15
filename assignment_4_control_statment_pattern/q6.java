import java.util.Scanner;

class TestClass{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int factor;
        System.out.println(" enter  number for factors  ");
        int n = sc.nextInt();
        for (int i= 1 ; i<=n;i++){
            factor = i ;
            if (n%i == 0)
             System.out.println(factor );  
        }
        
    }
}