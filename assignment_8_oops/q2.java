import java.util.Scanner;
class Dog {
    private String name ,breed ;
    public Dog (String name , String breed ){
        this.name = name ;
        this.breed= breed;
    }
    public  void setBreed(String breed){
        this.breed = breed;
    }
    public  void setName(String name){
        this.name = name ;
    }
    public void display(){
        System.out.println("enter the name of dog "+name);
        System.out.println("breed of dog is "+ breed);
    }
}
class Test {
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter number of dogg ");
        int n = sc.nextInt();
        Dog[] dog = new Dog[n];
        for (int i = 0 ; i < dog.length; i++){
            System.out.println("enter name of dog "+i+1 +"  ");
            String name = sc.next();
            System.out.println("enter breed  "+i+1 +"  ");
            String breed = sc.next();
            dog[i] = new Dog (name , breed );
        }
        for(Dog d : dog ){
            d.display();
        }
          dog[3].setName("saniya");
          for(Dog d : dog ){
            d.display();
        }
    }
}