class Test{
    public static void main(String args[]){
        String s1 = "mahima is best ";
        int count = 0 ;
        for (int i = 0 ; i<s1.length() ; i++){
            if(s1.charAt(i) != ' ')
            count++;
        }
        System.out.println("number of chars "+count );
        String s2 = "mahima is best is ";
        s2 = s2.replace(" ","");
        System.out.println(s2.length());
    }
}