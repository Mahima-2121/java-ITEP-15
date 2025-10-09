import java.util.Scanner;

class qq11{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter number ");
        int i = sc.nextInt();
        i =i%2;
        switch(i){
            case 0 :
                System.out.println("even");
                    break;
            case 1 :
                System.out.println("odd");
                    break;
        }
    }
}