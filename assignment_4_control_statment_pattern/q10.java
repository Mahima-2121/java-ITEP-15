import java.util.Scanner;

class TestClass{

    public static void main(String args[]){
        System.out.println("how many nubmber you want to print ");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count=0;
        for (int i = 0 ;i < 10 ; i++){
             if (i%2 == 0){
                System.out.println(i+",");
                count++;
             }
        }
    }
}