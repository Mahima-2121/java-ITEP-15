import java.util.Scanner;

class qq1 {
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    double radius , area  ;
    System.out.println("enter radius of circles ");
    radius = sc.nextInt();
    area = radius * radius * (3.14);
    System.out.println("area of is "+ area);
}
}