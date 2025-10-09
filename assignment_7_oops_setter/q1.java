class Employee {
    private int id , salary ;
    private String name ;
    public void setName( String name){
        this.name = name ;
    }
    public void setId(int id){
        this.id = id ;
    }
    public void setSalary( int salary){
        this.salary = salary;

    }
    public void display(){
        System.out.println("name : "+name);
        System.out.println("salary : "+salary);
        System.out.println("id : "+id);
        }
}
class Test{
    public static void main(String args[]){
        Employee obj = new Employee() ;
        obj.setId(2001);
        obj.setName("mahima");
        obj.setSalary(2000000);
        obj.display();
        
    }
}