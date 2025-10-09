import java.util.Scanner;

class Test {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter n : ");
        int   n = sc.nextInt();   
        char x = 'A'; 
        int i = 1 ;
        while (n != 0){
            if ( i%2 == 0){
                x = (char) (x + 32) ;
                System.out.print(x+"  ");
                 x = (char )(x - 32);
                 x = (char )(x + 1);
            }
            else
            {
            
                System.out.print(x+"  ");
                x = (char )(x + 1);
            }
             i++;
            n--;
        }
    }
}
    