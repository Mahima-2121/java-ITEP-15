import java.util.Scanner;

class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number of elements ");
        int n = sc.nextInt();
        int a[]= new int[n+1];
        for (int i = 0 ; i < n ; i++){
            a[i]=sc.nextInt();
        }
        for(int i = 0 ; i<a.length; i++){
            System.out.print(a[i]);
        }
        System.out.println("enter position ");
        int position = sc.nextInt();
        System.out.println("enter element  ");
        int element = sc.nextInt();
        int temp ;
        for (int i = a.length-1; i >= position ; i--){
            if(i == position){
                a[i] = element;
                break;
            }
            a[i] = a[i-1];
        }

        for(int i = 0 ; i < a.length ; i++){
            System.out.print(a[i]+"  ");      
          }
    }
}