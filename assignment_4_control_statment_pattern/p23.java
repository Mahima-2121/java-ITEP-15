import java.util.Scanner ;
class Pattern{
    private char n ;
    public void setN(char n ){
        this.n=n;
    }
    public void display(){
    for(char i = 'a' ; i<=n; i++){
        for (char j = 'a' ; j<= i;j++){
            if((j=='a') || (i==n) || i==j){
                System.out.print(j);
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
        System.out.println("enter charecter ");
         Scanner sc = new Scanner(System.in );
        char x = sc.next().charAt(0);
        Pattern obj = new Pattern();
        obj.setN(x);
        obj.display();
    }
}