import java.util.Scanner;

class qq20{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter value");
        char ch = sc.next().charAt(0);
        if((ch>='a' && ch<='z')||(ch >= 'A' && ch <= 'Z'))
        System.out.println("char is alphabet ");
        else 
        System.out.println("char is not alphabe");
    }}