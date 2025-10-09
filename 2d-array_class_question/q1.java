import java.util.Scanner;

class Test {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter numbers of row and columen ");
        int m = sc.nextInt();
        int n = sc.nextInt();
        int a[][] = new int[m][n];
        System.out.println(" enter elements ");
        for ( int r=0 ; r<a.length ; r++){
            for (int c=0 ; c<a[r].length ; c++){
                a[r][c]= sc.nextInt();
            }
        }
        for (int i = 0 ; i<a.length; i++){
            for (int j =0 ; j<a[i].length ; j++){
                System.out.print(a[i][j]+"  ");
            }
            System.out.println();
        }
        if (m == n ){ 
            System.out.println("element of digonal of matrix ");
        for ( int r=0 ; r<a.length ; r++){
            for (int c=0 ; c<a[r].length ; c++){
                if(r==c)
               System.out.print(a[r][c] +"  ");
            }
        } 
        }
        else 
        System.out.println("not a square matrix ");
    }
}