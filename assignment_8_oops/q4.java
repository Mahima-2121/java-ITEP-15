import java.util.Scanner;
class Circle{
    private double radius ;
    public Circle(double radius){
        this.radius= radius;
    }
    public void setRadius(double radius){
      this.radius=radius;
    }
    public void getRadius(){
        System.out.println(" radius of current object "+this.radius);
    }
    private double ar=1,cur=1;
    public double area(){
        return ar = 3.14*radius*radius;
    }
    public double curcumfrence(){
        return cur = 3.14*radius*2;
    }
    public void display(){
        System.out.println("area of circle "+ar + "\nperimeter of circle "+cur);
    }
}
class Test {
    public static void main (String... args){
        Scanner sc = new Scanner(System.in);
        Circle c1 = new Circle(100);
            c1.display();
            c1.getRadius();
            c1.setRadius(200);
            c1.getRadius();
            c1.display();
             }
}