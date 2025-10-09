import java.util.Scanner;

class TestClass{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int sum;
        System.out.println(" enter  number for table");
        int n = sc.nextInt();
        sum = n; 
        for (int i= 1 ; i<10;i++){
            sum = n + sum ;
               System.out.println(sum );
        }
      
    }
}