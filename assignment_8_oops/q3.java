import java.util.Scanner;
class Rectangle {
    private int length ;
    private int width ;
    public Rectangle(int length, int width){
        this.length=length;
        this.width=width;
    }
    public void area(){
         int ar = length*width;
         System.out.println("area of rectangle "+ar );
    }
    public void perimeter(){
         int peri = 2*(length+width);
         System.out.println("perimeter  of rectangle "+peri );
    }

}
class Test {
    public static void main (String... args){
        Scanner sc = new Scanner(System.in);
        Rectangle r1 =  new Rectangle(30 , 40);
        r1.perimeter();
        r1.area();
    }
}