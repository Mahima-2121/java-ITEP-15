import java.util.Scanner;

class qq2{
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the value of length of rectangle ");
        int l = sc.nextInt();
        System.out.println("enter the value of bredth of rectangle ");
        int b = sc.nextInt();
        double area;
        area = l*b;
        System.out.println("area of rectangle "+area);

    }
}