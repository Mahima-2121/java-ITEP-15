/*2. File Upload System

A web app allows file upload. But the file path provided by the user does not exist.

Which Java exception will occur?

How would you handle it so the program doesn’t crash?

Should you retry or show a friendly message to the user?*/
import java.util.Scanner;
import java.io.*;

class Read{
    public void uploadFile(String fileName) throws IOException{
        FileReader fr = new FileReader(fileName);
        BufferedReader br = new BufferedReader(fr);
        String line="";
        while((line=br.readLine()) != null) System.out.println(line);
        br.close();

    }
}

class Test{
    public static void main(String args[]){
        try{
            Read s = new Read();
            s.uploadFile("non.txt");
        }
        catch(IOException io){
            System.out.println("solvee....");
            io.printStackTrace();
        }
    }
}