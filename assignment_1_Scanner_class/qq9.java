
import java.util.Scanner;

class qq9{
 public static void main(String args[]){
    Scanner sc = new Scanner (System.in);
        System.out.println("enter num : ");
        int a = sc.nextInt();
        if(a < 0)
        System.out.println(" -ve ");
        else if (a > 0 )
        System.out.println(" +ve ");
        else
        System.out.println(" nither +ve nor -ve ");}}