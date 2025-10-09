import java.util.Scanner ;
class Pattern{
    private int n ;
    public void setN(int n ){
        this.n=n;
    }
    public void display(){
    for(int i = 1 ; i<=n; i++){
        for (int j = 1 ; j<= i;j++){
            if((j==1) || (i==n) || i==j){
                System.out.print("*");
            }
            else 
            System.out.print(" ");
        }
        System.out.println();
    }
    }
}
class Test{
    public static void main (String args[]){
        System.out.println("enter number of rows ");
         Scanner sc = new Scanner(System.in );
        int x = sc.nextInt();
        Pattern obj = new Pattern();
        obj.setN(x);
        obj.display();
    }
}