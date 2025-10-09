import java.util.Scanner;



class Test {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter n : ");
        int   n = sc.nextInt();    
        int i = 9 ;
        while (n != 0){
            System.out.print(i+" + ");
            i = i*10+9java;
            n--;
        }
    }
}
    