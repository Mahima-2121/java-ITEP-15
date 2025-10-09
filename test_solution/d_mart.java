import java.util.Scanner;
class Test{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter customer name");
        String name = sc.nextLine();

        System.out.println("Enter gendre (Male/Female):");
        String gender = sc.nextLine();

        String item1, item2, item3, item4, item5, item6, item7, item8, item9, item10;
        int q1, q2, q3, q4, q5, q6, q7, q8, q9, q10;
        double p1=10, p2=20, p3=30, p4=40, p5=50, p6=60, p7=70, p8=80, p9=90, p10=100;
        double t1, t2, t3, t4, t5, t6, t7, t8, t9, t10;
        double d1, d2, d3, d4, d5, d6, d7, d8, d9, d10;


        System.out.println("Enter name  of item 1: ");
        item1 = sc.nextLine();
        System.out.println("Enter quantity of item 1: ");
        q1 = sc.nextInt();
        t1 = q1 * p1;
        if  (q1 > 4){
            d1 = t1 * 0.95;
        } else {
            d1 = t1;
        }


        sc.nextLine();
        System.out.println("Enter name of  item 2: ");
        item2 = sc.nextLine();
        System.out.println("Enter the quantity of item 2: ");
        q2 = sc.nextInt();
        t2 = q2 * p2;
        d2 = t2;


        sc.nextLine();
        System.out.println("Enter the name of item 3: ");
        item3 = sc.nextLine();
        System.out.println("Enter  the quantity of item 3: ");
        q3 = sc.nextInt();
        t3 = q3 * p3;
        d3 = t3;
         
        
        sc.nextLine();
        System.out.println("Enter  the name of item  4; ");
        item4 = sc.nextLine();
        System.out.println("Enter the quantity of item 4: ");
        q4 = sc.nextInt();
        t4 = q4 * p4;
        d4 = t4;

        sc.nextLine();
        System.out.println("Enter the name  of item 5: ");
        item5 = sc.nextLine();
        System.out.println("Enter the quantity of item 5: ");
        q5 = sc.nextInt();
        t5 = q5 * p5;
        d5 = t5 * 0.90;


        sc.nextLine();
        System.out.println("Enter the name of item 6: ");
        item6 = sc.nextLine();
        System.out.println("Enter the quantity of  item 6: ");
        q6 = sc.nextInt();
        t6 = q6 * p6;
        d6 = t6;


        sc.nextLine();
        System.out.println("Enter the  name of item 7: ");
        item7 = sc.nextLine();
        System.out.println("Enter the quantity of item 7: ");
        q7 = sc.nextInt();
        t7 = q7 * p7;
        d7 = t7;


        sc.nextLine();
        System.out.println("Enter the name of item 8: ");
        item8 = sc.nextLine();
        System.out.println("Enter the quantity of item 8: ");
        q8 = sc.nextInt();
        t8 = q8 * p8;
        d8 = t8;


        sc.nextLine();
        System.out.println("Enter the name of item 9: ");
        item9 = sc.nextLine();
        System.out.println("Enter the quantity of item 9: ");
        q9 = sc.nextInt();
        t9 = q9 * p9;
        d9 = t9;


        sc.nextLine();
        System.out.println("Enter the name of item 10: ");
        item10 = sc.nextLine();
        System.out.println("Enter the name of  quantity of item 10: ");
        q10 = sc.nextInt();
        t10 = q10 * p10;
        d10 = t10 * 0.85;



        double actualTotal = t1 + t2 + t3 + t4 + t5 + t6 + t7 + t8 + t9 + t10;
        double discountTotal = d1 + d2 + d3 + d4 + d5 + d6 + d7 + d8 + d9 + d10;


        double billDiscount = 0;
        if (discountTotal > 10000){
            billDiscount = discountTotal * 0.15;
        } else if (discountTotal > 5000){
            billDiscount = discountTotal * 0.10;
        }

        discountTotal -= billDiscount;


        double gst = discountTotal * 0.1;
        


        sc.nextLine();
        System.out.println("Do you want carry bag? (yes/no): ");
        String carrybag = sc.nextLine();
        double bagcharge = carrybag.equals("yes") ? 10 : 0;
String gift = gender.equals("female") ? "Cadeberry" : "Ledger Wallet";

        double finalAmount = discountTotal + gst + bagcharge;
        double totalfinal = actualTotal + gst + bagcharge;

        
        


        System.out.println("\n\t\t\t\tD-Mart");
        System.out.println("Name : " + name + "\t\tDate: 21/7/2025\n");
        System.out.println("----------------------------------------------------------------------------------------------------\n");
        System.out.println("Item Name\tQuantity\tPrice\tTotal\tAfter Discount" );
        System.out.println(item1+"\t\t"+q1+"\t\t"+p1+"\t"+t1+"\t"+d1);
        System.out.println(item2+"\t\t"+q2+"\t\t"+p2+"\t"+t2+"\t"+d2);
        System.out.println(item3+"\t\t"+q3+"\t\t"+p3+"\t"+t3+"\t"+d3);
        System.out.println(item4+"\t\t"+q4+"\t\t"+p4+"\t"+t4+"\t"+d4);
        System.out.println(item5+"\t\t"+q5+"\t\t"+p5+"\t"+t5+"\t"+d5);
        System.out.println(item6+"\t\t"+q6+"\t\t"+p6+"\t"+t6+"\t"+d6);
        System.out.println(item7+"\t\t"+q7+"\t\t"+p7+"\t"+t7+"\t"+d7);
        System.out.println(item8+"\t\t"+q8+"\t\t"+p8+"\t"+t8+"\t"+d8);
        System.out.println(item9+"\t\t"+q9+"\t\t"+p9+"\t"+t9+"\t"+d9);
        System.out.println(item10+"\t\t"+q10+"\t\t"+p10+"\t"+t10+"\t"+d10);
        System.out.println("------------------------------------------------------------------------------------------------------------\n");
        System.out.println("\t\t\t\t\tA.P \tD.P");
        System.out.println("\t\t\t\t\t"+actualTotal+"\t"+discountTotal);
        System.out.println("Gift- "+gift+"\t\t\t0.00\t0.00");
        System.out.println("Carrybag :"+ carrybag+"\t\t\t\t" + bagcharge);
        System.out.println("GST (10%)\t\t\t\t "+gst+"\t"+Math.floor(gst));
        System.out.println("------------------------------------------------------------------------------------------------------------\n");
        System.out.println("\t\t\t\t\t" + Math.floor(totalfinal) + "\t" + Math.floor(finalAmount));
        System.out.println("\t\t\t\t\t\t Thank you");
        System.out.println("\t\t\t\t\t\t To visit us");
        System.out.println("\t\t\t\t\t\t D-Mart");
       







    }
}