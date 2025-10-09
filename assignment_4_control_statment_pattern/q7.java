import java.util.Scanner;

class TestClass{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int factor , count = 0;
        System.out.println(" enter  numbe  ");
        int n = sc.nextInt();
        for (int i= 1 ; i<=n;i++){
            factor = i ;
            if (n%i == 0)
             count = ++count;  
        }
        if (count >2)
        System.out.println(" this is not prime ");
        else 
        System.out.println(" this is  prime ");
    }
}