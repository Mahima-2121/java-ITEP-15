import java.util.Scanner ; 
class qq1{
    public static void main (String args[]){
        int  b = 70  ,ar ,pe=230 ;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter length - ");
        int l= sc.nextInt();
        b=(pe/2)-l;
        ar = l*b;
        System.out.println("area of rectangle is  "+ ar) ;
        System.out.println("breadth of rectangle is  "+ b) ;    }
}