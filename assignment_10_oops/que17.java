/*17) Create a class Employee with(empNo ,salary and totalSalary)  with following 	features.
Only parameterized constructor;
totalSalary always represent total of all the salaries of all employees created.
empNo should be auto incremented.
display total employees and totalSalary using class method.

18) Create class Product (pid, price, quantity) with parameterized constructor.Create a main function in different class (say XYZ) and perform following task:
Accept five product information from user and store in an array
Find Pid of product with highest price.
Create method (with array of product’s object as argument) in XYZ class to calculate and return total amount spent on all products. (amount spent on single product=price of product * quantity of product).

19) Make list of Students having name, roll no., age, score. Write a program to accept 10 students record and arrange the Students based on the score group [0-50], [50-65],[65-80],[80-100].

20)Create class Tile to store the edge length of a square tile , and create another class Floor to store length and width of a rectangular floor. Add method totalTiles(Tile t) in Floor class with Tile as argument to calculate the whole number of tiles needed to cover the floor completely.
*/

class Employee{

    private static int cnt = 0 ;
    private String name ;
    private double salary ;
    private static double total = 0 ;
    private int empNo ;
    public Employee(String name , double salary ){
        this.name = name ; 
        this.salary = salary ;
        ++cnt;
        this.empNo = cnt ;
        total = salary + total ;

    }  

    public void display(){
        System.out.println("name of employee "+name );
        System.out.println("id of employee "+empNo );
        System.out.println("salary of employee "+salary );
    } 
    public void displayNums(){
        System.out.println("number of employee "+cnt );
        System.out.println("total salary of emploies "+total );
    }

}

class List {
    ArrayList <Employee> emp = new ArrayList <Employee> ();
    public void addEmployee(Employee e){
        emp.add(e);
    }
    public void 
}