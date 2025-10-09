import java.util.Scanner;

class Test{
    public static void main(String args[]){
        int i = 1 , pro = 1;
    
        System.out.print("enter n ");
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
        while (i != (n+1)){
            System.out.print(pro+" ");
            i++;
             pro = i*i*i;
             
        }
    }
    }