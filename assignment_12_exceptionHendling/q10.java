/*10. Try-with-Resources

👉 Open a file using try-with-resources (Java 7+) and show that the file closes automatically without finally.*/
import java.util.Scanner ;
import java.io.*;

class A {
    public void readFile(String filename){
    
           /* FileReader f1 =  new FileReader(filename);
            BufferedReader br = new BufferedReader(f1);
            String line = "";*/
            try(BufferedWriter bw = new BufferedWriter(new FileWriter(filename))){
                bw.write("good morning,jao yaha se , jay shree ram");
            }catch(IOException io)
            {
                io.printStackTrace();
            }
            
           // System.out.println(line);
           /* while( (line = br.readLine())!=null) 
            {
               
                System.out.println(line);
        
            }*/
           // f1.close();
           // br.close();
        
    }
}

class Test{
    public static void main (String args[]){
        A a1 = new A();
   
            a1.readFile("abc.txt");
       
       
    }
}