/*16) Create a class Person with properties (name and age) with following features.
Default age of person should be 18.
A person object can be initialized with name and age.
Method to display name and age of person.*/

class Person {
    private String name ;
    private int age = 18 ;
    public Person(){};
    public Person(String name , int age ){
        this.name = name ;
        this.age = age ;
    }
    public void setData(String name , int age){
        this.name = name ;
         this.age = age;
    }
    public Person(String name ){
        this.name = name ;
    }
    public String getName(){
        return name ;
    }
    public int getAge(){
        return age ;
    }
    public String display(){
        return ("name of person : "+ name + " age : "+age );
    }
}
class Test{
    public static void main (String args[]){
        Person per[]= new Person[3];
         per[1] = new Person("mahima");
         per[2] = new Person("khishi ", 31);
         per[0] = new Person();
        per[0].setData("saniya ", 40 );
        for (Person p : per ){
            String result = p.display();
            System.out.println(result);
        }
    }
}