import java.util.Scanner;
class Person {
    private String name ;
    private int age ;
    public Person(String name , int age  ){
        this.name = name ;
        this.age=age;
    }
    public void display(){
        System.out.println(" name : "+name);
        System.out.println(" age : "+age);
    }
}
class Test {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        
        System.out.println("enter your name ");
        String name1 = sc.next();
       
        System.out.println("enter your age ");
        int age1 = sc.nextInt();
       
        System.out.println("enter your name ");
        String name2 = sc.next();
        
        System.out.println("enter your age ");
        int age2 = sc.nextInt();
        Person p1 = new Person(name1,age1);
        Person p2 = new Person(name2,age2);
        p1.display();
        p2.display();
    }
}