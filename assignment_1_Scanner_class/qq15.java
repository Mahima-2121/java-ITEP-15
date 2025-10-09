import java.util.Scanner;

class qq15{
    public static void main(String args[]){
      int year ;
      Scanner sc = new Scanner(System.in);
       System.out.println("enter year ");
       year = sc.nextInt();
       int n = year%100;
       if (n%4 == 0 ){
       System.out.println("leep year ");
       }
       else 
       System.out.println("normal year ");
    }
    
}