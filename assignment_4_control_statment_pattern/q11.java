import java.util.Scanner ;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("how many number you want to print ");
        int n = sc.nextInt();
        int count = 0 , i= 1 ;
        while(count != n){
            if(i%2==1){
                count++;
                System.out.print(" "+i +",");
            }
            i ++ ;
        }
    }
}