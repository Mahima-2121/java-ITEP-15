import java.util.Scanner;

class qq12{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number in small letter ");
        char i = sc.next().charAt(0);
        switch(i){
                case 'a' :
                case 'e' :
                case 'i' :
                case 'o' :
                case 'u' :
                System.out.println(i + " is a vowel.");
                break;
                default:
                System.out.println(i + " is not a vowel.");          
        }
    }
}