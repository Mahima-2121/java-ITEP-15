class Test{
    public static void main (String args[]){
        String s1 = " my name is mahima ";
        int vov =0 ;
        int con = 0 ;
        for (int i = 0 ;i<s1.length() ; i++){
            if("aeiou".indexOf(s1.charAt(i)) != -1){
                vov++;
            }
            else 
            con++;
        }
        System.out.println("number of vovel "+vov + "\nconsonent = "+con);

        String s2 = "MAhumaMAHiidh";
        for(int i = 0 ; i<s2.length() ; i++){
            if("aeiou".contains(s2.charAt(i)+"")) vov++;
            else con++;
        }
        System.out.println("number of vovel "+vov + "\nconsonent = "+con);
    }
}