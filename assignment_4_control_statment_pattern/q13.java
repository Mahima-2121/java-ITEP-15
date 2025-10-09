import java.util.Scanner;
 class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("give me a number ");
        int n = sc.nextInt();
        int i = n;
        while (i!= 0){
            System.out.println(i);
            i--;
        }
    }
 }