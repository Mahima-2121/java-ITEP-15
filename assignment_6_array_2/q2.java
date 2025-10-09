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
        int max = 0 , min = a[0];
        for (int j = 0 ; j < a.length ; j++){
            if (a[j]>max)
            max = a[j];
            if (a[j]<min)
            min = a[j];
        }
        System.out.println("max num = "+max);
             System.out.println("min num = "+min);
    }
}