import java.util.Scanner;

class q11{
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        System.out.println("plz enter your age ");
        int age = sc.nextInt();
        System.out.println("are you single ");
        char ms = sc.next().charAt(0);
        System.out.println("plz enter your gender ");
        char ch = sc.next().charAt(0);
            if(ch == 'f' )
            System.out.println("you can only work in urban area ");
            if (ch == 'm' && age > 20 && age < 60 )
            System.out.println("you can only work anywhere ");
                System.out.println("char is in lower case ");
            if(ch == 'm' && age < 60 && age > 40)
            System.out.println("you can only work in urban area");
            else 
            System.out.println("ERROR");
    }}