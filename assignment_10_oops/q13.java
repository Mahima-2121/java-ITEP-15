import java.util.Scanner;
class Circle{
    private double r ;
    private double area;

    public Circle(){};

    public void inputRadius(){
        System.out.println("enter radius of circle ");
        this.r = sc.nextDouble();
    }

    public double area(){
        return r*r*(3.14);
    }

    public void display(){
        System.out.println("Area of circle is : "+ area());
    }
}

class Test {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
         Circle c1 = new Circle();
          c1.inputRadius();
          c1.display();
    }
}