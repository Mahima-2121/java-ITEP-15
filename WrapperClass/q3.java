/*"Hello 1 world 2 welcome 3"*/

class Test{
    public static void main(String args[]){
        String s1 = "hello 1 world 2 mahima 3 is 40 ";
        int sum = 0 ;
        char[] ch = s1.toCharArray();
        for(int i = 0 ; i<ch.length ; i++){
            if(Character.isDigit(ch[i])){
               sum = sum + Character.getNumericValue(ch[i]);
            }
        }
        System.out.println("sum is : "+sum );
    }
}