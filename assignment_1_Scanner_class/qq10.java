import java.util.Scanner;

 class qq10 {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("enter the number between one to five");
        int i = sc.nextInt();
        
        switch (i){
         case 1:
                    System.out.println("One");
                    break;
         case 2:
                    System.out.println("two");
                    break;
         case 3:
                    System.out.println("three");
                    break;
         case 4:
                    System.out.println("four");
                    break;
         case 5:
                    System.out.println("five");
                    break;
        }

    }
 }