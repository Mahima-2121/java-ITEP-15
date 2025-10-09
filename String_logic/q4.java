class Test{
    public static void main(String args[]){
        String s1 = "lalal";
        String s2 = "";
        s2 = new StringBuilder(s1).reverse().toString();
        if(s1.equals(s2))
        System.out.println("is palindrome..");
        else 
        System.out.println("is not palindrome..");
        for(int i = 0 , j = s1.length()-1 ; i < j ; i++ ,j--){
            if(s1.charAt(i) != s1.charAt(j)){
            System.out.println("is not palindrome..");
            break;
            }
        }
        System.out.println("is palindrome..");
    }
}