/*
9. Throws Keyword

👉 Write a method readFile(String fileName) that uses FileReader. Declare it with throws IOException and handle it in main().*/

import java.util.Scanner ;
import java.io.*;

class A {
    public void readFile(String filename)throws IOException{
    
            FileReader f1 =  new FileReader(filename);
            BufferedReader br = new BufferedReader(f1);
            String line = "";
            FileWriter fw = new FileWriter(filename);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("good morning");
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
        try{
            a1.readFile("abc.txt");
        }catch(IOException io)
        {
            io.printStackTrace();
        }
       
    }
}