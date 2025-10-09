import java.util.Scanner;

 class qq13 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the 1st number ");
        int k = sc.nextInt();
        System.out.println("enter the 2nd number ");
        int j = sc.nextInt();
        System.out.println("enter expression ");
        char i = sc.next().charAt(0);
        switch (i){
         case '+':
                    System.out.println("addition "+(k+j));
                    break;
         case '-':
                    System.out.println("subtraction  "+(k-j));
                    break;
         case '*':
                    System.out.println("multiplication "+(k*j));
                    break;
         case '/':
                    System.out.println("division "+(k/j));
                    break;
        default:
               System.out.println("wrong evpression");
        }

    }
 }