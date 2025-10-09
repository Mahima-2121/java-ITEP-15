/*convert into numeric 
"1 2 3 4 5 6 7 8 9 10"*/
class Test{
    public static void main (String args[]){
        String s1 = "1 2 3 4 5 6 7 8 ";
        Integer sum = new Integer(0) ;
        String str[] = s1.split(" ");
         for (int i = 0 ; i<str.length; i++){
            Integer a = Integer.parseInt(str[i]);
            sum = sum + a;
         }
         System.out.println("sum is : " +sum);
    }
}