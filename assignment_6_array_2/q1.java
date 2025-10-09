import java.util.Scanner;
class Test {
    public static void main(String args []){
        boolean t = false ;
        int a[] = {1,2,3,6,5,7};
        for (int i = 1 ; i < a.length-1 ; i++ ){
            if((a[0]>a[1])||(a[a.length-1]>a[a.length-2])||(a[i]>a[i-1] && a[i]>a[i+1]))
            t = true ;
        }
        if (t)
        System.out.println("peak element found ");
        else 
        System.out.println("not found ");
    }
}