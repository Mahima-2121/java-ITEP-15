/*Problem 2: Employee Management System 

Abstract class Employee:

id, name, salary fields

abstract method calculateSalary()

concrete method showDetails()

Subclasses:

FullTimeEmployee (salary = fixed monthly)

PartTimeEmployee (salary = hourly * rate)

Intern (stipend based)

Interface BonusEligible with method giveBonus().

Only FullTimeEmployee and PartTimeEmployee should implement BonusEligible.

In main class, create employees and calculate salary + bonus.*/
interface Bonus {
    void bonus(int bonusAmount);
}
abstract class Employee{
    private int id ;
    private String name ;
    private String salaryField ;
    public Employee(int id ,String name ){
        this.name = name ;
        this.id = id ;
    }
    abstract public void calculateSalary();

    public void showDetails(){
       calculateSalary();
    }
}
class FullTimeEmployee extends Employee implements Bonus {
    static private double fixed = 40000 ;
    private double bonusAmount ;
    public FullTimeEmployee(int id , String name  ){
        super(id , name );
    }
    public void calculateSalary(){
        System.out.println("your total salary is "+(fixed + bonusAmount));
    }
    public void bonus(int bonusAmount){
        this.bonusAmount = bonusAmount;
        System.out.println("you have recive bonus of " + bonusAmount);
    }
}
class Test {
    public static void main (String args[]){
        FullTimeEmployee f1 = new FullTimeEmployee(201 , "mahima");
        f1.bonus(200);
    }
}