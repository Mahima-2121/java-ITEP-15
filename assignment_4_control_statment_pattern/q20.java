import java.util.Scanner;

class q20{
    public static void main(String args[]){
        int x = 7 ,i = 0;
    
        System.out.print("enter n ");
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        while (i != n){
            System.out.print(x+" ");
            x = x+7;
            i++;
        } 
    }
}