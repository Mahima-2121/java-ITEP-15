uimport java.util.Scanner;

class qq6{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter peremeter of triangle   ") ;
        int pe = sc.nextInt();
        System.out.println("entwr s1  ") ;
        int s1 = sc.nextInt();
        System.out.println("entwr s2   ") ;
        int s2 = sc.nextInt();
        double ar    ;
        ar = 0.5*(s1*s2);
        
        System.out.println("area of tringle is  "+ ar) ;
        
    }
    }