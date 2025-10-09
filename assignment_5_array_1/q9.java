import java.util.Scanner;

class Test {
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements ");
        int n = sc.nextInt();
        int a[]= new int[n];
        for (int i = 0 ; i<a.length ; i++){
            a[i]=sc.nextInt();
        }
        System.out.println("enter position ");
        int position = sc.nextInt();
         System.out.println("element at the position "+(position+1)+" is "+ a[position-1]);

    }
}