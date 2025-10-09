import java.util.Scanner;

class Test {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter n : ");
        int   n = sc.nextInt();    
        int i = 1 ;
        while (i!=(n+1)){
            if (i%5 != 0)
             System.out.print(i + "  ");
             else 
              System.out.print("hello  ");
            i++;
        }
    }
}