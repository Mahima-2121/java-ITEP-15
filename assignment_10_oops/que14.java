/*4) Create a class MathOperation with two data member X and Y to store the operand and third data member R to store result of operation.Create method members
init - to input X and Y from user
add - to add X and Y and store in R
multiply - to multiply X and Y and store in R
power - to calculate X Y and store in R
display- to display Result R

15) Create a class MathOperation containing method ‘multiply’ to calculate multiplication of following arguments.
two integers
three float
all elements of array
one double and one integer

16) Create a class Person with properties (name and age) with following features.
Default age of person should be 18.
A person object can be initialized with name and age.
Method to display name and age of person.*/

import java.util.Scanner;
class MathOperation{
    private int x,y;
    private double r ;
    public MathOperation(){};
    public void setData(int x , int y ){
        this.x =x ;
        this.y =  y ;
    }
    public int add (){
        return (x+y);
    }
    public int multiplication(){
        return(x*y);
    }
    public double divide(){
        return ((double)x/y);
    }
    public int substrection(){
        return (x-y);
    }
    public void display(){
        System.out.println("result of sum "+add()+"\t substrection "+substrection()+"\t multiplication "+multiplication()+"\t devison "+divide());
    }
}

class Test{
    public static void main (String args[]){
        int x =10 ,y = 5 ;
        MathOperation m1 = new MathOperation();
        m1.setData(x,y);
        m1.display();
    }
}