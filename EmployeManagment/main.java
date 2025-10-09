import java.util.Scanner ;
import java.io.*;

import java.util.ArrayList;
import java.io.*;

class Employee implements Serializable {
    private int id ;
    private String name ;
    private double  salary ;
    private String joiningDate ;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public void setJoiningDate(String joiningDate) {
        this.joiningDate = joiningDate;
    }

    public Employee(int id, String name, String joiningDate , double salary ) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }

    public Employee() {
    }
    

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getSalary() {
        return salary;
    }

    public String getJoiningDate() {
        return joiningDate;
    }
    
    public String toString(){
        return "name : "+ this.getName() + "\t Id : " + this.getId() +"\t salary : " + this.getSalary() + "\t joining Date : " +this.getJoiningDate();
    }
}


class ManagData{
    public void addEmployee(int id , String name , String joiningDate ,double salary){
        try{
            File file = new File("employee.txt");
            if (! file.exists()){
                file.createNewFile();
                FileOutputStream fout = new FileOutputStream("employee.txt" , true);
                String empData = id + " , " + name + " , " + joiningDate + " , " + salary +"\n";

                fout.write(empData.getBytes());

                fout.close() ;
                System.out.println("Employee added successfuly...");
            }

            else {
                FileOutputStream fout = new FileOutputStream("employee.txt" , true);
                String empData = id + " , " + name + " , " + joiningDate + " , " + salary +"\n";

                fout.write(empData.getBytes());

                fout.close() ;
                System.out.println("Employee added successfuly...");
            }
        }
        catch(Exception ex ){
            ex.printStackTrace();
        }
    }

    public void readEmployee(){
        try{
            FileInputStream fin = new FileInputStream("employee.txt");
            int i ;
            StringBuilder sb = new StringBuilder();
            while((i = fin.read()) != -1 ){
                sb.append((char)i);
            }
            fin.close();
             
             String[] lines = sb.toString().split("\n");
        }
    }
}

/*---


            // Now process line by line
            String[] lines = sb.toString().split("\n");

            System.out.println("Employee Records:");
            for (String line : lines) {
                if (line.trim().isEmpty()) continue; // skip empty lines

                String[] data = line.split(",");
                int id = Integer.parseInt(data[0]);
                String name = data[1];
                String joiningDate = data[2];
                double salary = Double.parseDouble(data[3]);

                System.out.println("ID: " + id + ", Name: " + name +
                        ", Joining Date: " + joiningDate + ", Salary: " + salary);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}*/

class Test{
    public static void main (String args[]){
        ManagData e = new ManagData();
        e.addEmployee(201 , "mahima" , "21july" , 40000);
    }
}