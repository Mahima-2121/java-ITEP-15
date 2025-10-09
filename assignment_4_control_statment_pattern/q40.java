import java.util.Scanner;
class noOfEvenOdd{
    private int n , a=0 , b=0 ;
    public void setN(int n){
        this.n=n;
    }
    public void display(){
        for (int i = 1 ; i<=n ; i++){
          if (i%2!=0)
          a++;
          else 
          b++;
        }
        System.out.println("number of odd digit "+a);
         System.out.println("number of even digit "+b);
    }
}
class Test {
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number ");
        int n = sc.nextInt();
        noOfEvenOdd a = new noOfEvenOdd();
        a.setN(n);
        a.display();
    }
}