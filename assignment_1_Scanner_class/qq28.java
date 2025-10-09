import java.util.Scanner;

class qq28{

    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    System.out.println("enter your salary ");
    int salary = sc.nextInt();
    if(salary <= 10000){
        double hra = salary*0.20;
        double da = salary*0.80;
        System.out.println("gross salary is equal "+(salary+hra+da));
    }
    else if(salary > 10000 && salary <= 20000){
        double hra = salary*0.25;
        double da = salary*0.90;
        System.out.println("gross salary is equal "+(salary+hra+da));
    }
    else {
        double hra = salary*0.30;
        double da = salary*0.95;
        System.out.println("gross salary is equal "+(salary+hra+da));
    }
    }
}