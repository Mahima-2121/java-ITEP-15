import java.util.Scanner;
class Test {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter number of element ");
        int n = sc.nextInt();
        int a[] = new int[n];
        for(int i = 0 ; i < a.length ;i++ ){
            a[i] =  sc.nextInt();
        }
        
        for (int j = a.length ; k =0 ; j > 0 ; k < a.length ; j-- , k++;){
            a[j]=a[k];
        }
        System.out.println("after reversing ");
        for (int i = 0 ; i<a.length ; i++){
        System.out.println(a[i]);
        }
    }
}