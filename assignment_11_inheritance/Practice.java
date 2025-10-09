import java.util.Scanner;
class TestMain{

    static void checkAge(int age){
        if(age< 18)
        throw new ArithmeticException ("Your not eligible to vote");
        else
        System.out.println("Welcome to vote");
    }

    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);

        System.out.println("Enter age : ");
        000 age = sc.nextInt();
        TestMain.checkAge(age);
    }
}