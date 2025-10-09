// occurence of all elements in array
import java.util.Scanner;
class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        
        int n =  sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter elements ");
        for(int i =  0 ; i<arr.length; i++){
            arr[i]= sc.nextInt();
        }
        boolean b[] =  new boolean[n];
        for (int i = 0 ; i <arr.length-1 ;i ++){
            if(b[i])
             continue ;

             
             int cnt = 1 ;  
            System.out.print(arr[i]+"  in array is ");
            for (int j = i+1 ; j<arr.length; j++){
                     if(arr[i]==arr[j])
                     {
                     cnt++;
                     b[j]=true;
                     }
            }
             System.out.println(cnt);
            
        }
    }
}