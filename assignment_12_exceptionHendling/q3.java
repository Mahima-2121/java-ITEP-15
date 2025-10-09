/*3. ArrayIndexOutOfBoundsException

👉 Create an array of size 5. Ask the user for an index and print the element. Handle the case when the index is out of range.

// Expected
Enter index: 8
java.lang.ArrayIndexOutOfBoundsException caught*/

import java.util.Scanner;
class Test {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        int a[] = new int [3];
        try{
        for (int i = 0 ; i <= 3 ; i++){
             a[i] =  sc.nextInt();
        }
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
        }
        finally{
             
        }
    }
}