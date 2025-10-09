import java.util.Scanner ;

class Test{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("up to what you want to print  ");
        int n = sc.nextInt();
        int   i= 0 ;
        while(i != n){
            if(i%2!= 0){
                System.out.print(" "+i +",");
            }
            i ++ ;
        }
    }
}