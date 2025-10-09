       import java.util.Scanner;
        class Test{
        public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        
        System.out.println("enter number elements ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("enter elements ");
        for (int i = 0 ; i <=n-1 ; i++){
            System.out.println("enter element "+ (i+1));
            a[i] = sc.nextInt();
        }
        int sum = 0 ;
        System.out.println("entered data ");
           for (int i = 0 ; i <=n-1 ; i++){
            System.out.println(a[i]);
            sum = sum + a[i];
        }
        System.out.println("sum of elements : "+sum);
    }
 }