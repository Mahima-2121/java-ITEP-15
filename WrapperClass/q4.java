/*Q4. WAP (Write A Program) to enter the name of the user and check whether it is a valid name or not.*/
import java.util.Scanner;
class Test{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        boolean isValid = true ;
        System.out.println("enter your name : ");
        String name = sc.nextLine();
        
        for(int i = 0 ; i< name.length(); i++ ){
           char ch = name.charAt(i);
           if(!(Character.isLetter(ch) || ch == ' ')){
            isValid = false ;
            break ;
           }
        }
    
    if (isValid) {
        System.out.println("Valis name ");
    }
    else 
    System.out.println("invalid name ");
    }
}