import java.util.Scanner;

class q9{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a charecter ");
        char ch = sc.next().charAt(0);
            if(ch < 'z' && ch > 'a')
                System.out.println("char is in lower case ");
            else if(ch < 'Z' && ch > 'A')
                System.out.println("char is in upper case ");
            else 
                System.out.println("invalid value ");
    }}