import java.util.Scanner;

class MathOperation {
    int X, Y, R;

    // method to input X and Y
    void init() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter value of X: ");
        X = sc.nextInt();
        System.out.print("Enter value of Y: ");
        Y = sc.nextInt();
    }

    // method to add
    void add() {
        R = X + Y;
    }

    // method to multiply
    void multiply() {
        R = X * Y;
    }

    // method to calculate power (X^Y)
    void power() {
        R = (int) Math.pow(X, Y);
    }

    // method to display result
    void display() {
        System.out.println("Result = " + R);
    }

    public static void main(String[] args) {
        MathOperation obj = new MathOperation();

        obj.init();

        obj.add();
        obj.display();

        obj.multiply();
        obj.display();

        obj.power();
        obj.display();
    }
}
