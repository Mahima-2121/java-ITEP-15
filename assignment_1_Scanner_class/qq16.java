import java.util.Scanner;

class qq16{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter 'f' if you want to convet temperature into fahrenheit or 'c' to convert in to celcuis ");
        char ch = sc.next().charAt(0);
        if(ch == 'f'){
            System.out.println("enter temprature in celcius ");
            double c = sc.nextDouble();
            double f = (c - 32 )*5/9;
            System.out.printf("Temperature in Fahrenheit: "+f+"  Temperature in Celsius: "+c);
        }
        if(ch == 'c'){
            System.out.println("enter temprature in fahrenheit ");
            double f = sc.nextDouble();
            double c = (f *9/5 )+32;
            System.out.printf("Temperature in Fahrenheit: "+f+"  Temperature in Celsius: "+c);
        }
    }
}