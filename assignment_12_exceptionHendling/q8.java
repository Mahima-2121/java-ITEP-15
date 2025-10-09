/*
8. Checked vs Unchecked Exception

👉 Write a program with a method that throws IOException (checked) and another that
 throws ArithmeticException (unchecked). Show the difference in compiler behavior.*/

 import java.util.Scanner;
 import java.io.IOException;
 import java.io.FileReader;

 class A{
    public void op () throws IOException{
        FileReader f1 = new FileReader("none.txt");
        f1.read();
        f1.close();
    }
    public void opp () throws ArithmeticException {
        double x = 20/0 ;
        System.out.println(x);
    }
 }

 class Test{
    public static void main (String args[]){
        A a1 = new A();
        try{ 
            a1.op();
         
        }
        catch (IOException e ){
            System.out.println("handled...");
        
        }
          a1.opp();

    }
 }