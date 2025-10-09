import java.util.Scanner;

class q5{
    public static void main(String args []){
        int a,b,c;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your age ");
        a = sc.nextInt();
        b = sc.nextInt();
        c = sc.nextInt();
        if(a>b && a>c)
        {System.out.println("A is oldest ");
        if(b>c)
        System.out.println("C is youngest  ");
        else 
        System.out.println("B is youngest ");
        }
        else if(b>c){
            System.out.println("B is oldest ");
            if(a>c)
            System.out.println("A is youngest  ");
            else
            System.out.println("C is youngest  ");
        }
        else 
        System.out.println("C is oldest  ");
        if(a>b)
        System.out.println("B is youngest  ");
        else
          System.out.println("A is youngest  ");
    }}