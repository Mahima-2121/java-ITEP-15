import java.util.Scanner;
class Strong {
    private int n , fact = 1 ,  sum = 0 ;
    private int n2 = n ;
    private int  n3 = n ;
    int num ;
    public void setN(int n ){
        this.n = n ; 
    }
    public void display(){
        int digit = 0;
       while (n != 0){
        digit++;
        n = n/10;
       }
       System.out.println("number of digit "+digit );
       while (n2 !=0){
        num = n2% 10 ;
        for (int i = 1 ; i<=num;i++){
            fact = fact *i;
        }
        sum = sum + fact ;
        n2 = n2/10 ;
       }
       if (sum == n3 )
       System.out.println("number is strong ");
       else 
       System.out.println("number is not strong ");
    }
}
class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a number ");
        int n = sc.nextInt();
        Strong obj = new Strong();
        obj.setN(n);
        obj.display();
    }
}