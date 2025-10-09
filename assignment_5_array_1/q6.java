import java.util.Scanner ;

class Test {
    public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the number of element ");
        int n  = sc.nextInt();
        int temp ; 
        int a[] = new int[n];
        for (int i =0 ; i< n ; i++){
            a[i]= sc.nextInt();
        }
        for( int k = 0 ; k < a.length ; k++){
            for ( int j = k+1 ; j< a.length-1 ; j++){
                       if( a[k]> a[j]){
                        temp = a[k];
                        a[k] = a[j];
                        a[j] = temp;
                       }
            }
        }
        System.out.println("entered data ");
        for (int l =0 ; l<n ; l++){
            System.out.println(a[l]);
        }
    }
}