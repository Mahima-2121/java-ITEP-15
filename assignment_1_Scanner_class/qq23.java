import java.util.Scanner;

class qq23{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a num from 1 to 7");
        int i = sc.nextInt();
        switch(i){
                case 1 :
                    System.out.println("sunday");
                    break;
                case 2 :
                    System.out.println("monday");
                    break;
                case 3 :
                    System.out.println("tuesday");
                    break;
                case 4 :
                    System.out.println("wednusday");
                    break;
                case 5 :
                    System.out.println("thusday");
                    break;
                case 6 :
                    System.out.println("friday");
                    break;
                case 7 :
                System.out.println(" ssturday.");
                break;
                default:
                System.out.println(" invalid value");          
        }
    }
}