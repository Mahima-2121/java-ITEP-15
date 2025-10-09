import java.util.Scanner;

class qq3{
    public static void main(String args []){
        double percent ;
        Scanner sc = new Scanner (System.in);
        System.out.println("enter marks of subject ");
        int A = sc.nextInt();
        System.out.println("enter marks of subject ");
        int B = sc.nextInt();
        System.out.println("enter marks of subject ");
        int C = sc.nextInt();
        System.out.println("enter marks of subject ");
        int D = sc.nextInt();
        percent = ((A+B+C+D)/4);
        System.out.println("percentage of student is "+ percent);
    }
}