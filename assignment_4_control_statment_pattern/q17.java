import java.util.Scanner;

class Test{
 public static void main(String args[]){
    System.out.println("enter the n ");
    Scanner sc = new Scanner(System.in);
    int  n = sc.nextInt();
    int y= 1 ;
        for (int j =0 ; j<=n ; j++){
            y = y+j;
            System.out.print(y+",");
        }
    
    
 }
}