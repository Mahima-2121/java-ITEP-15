class Test{
    public static void main(String args[]){
        String str =" mahima  thakur ";
        String ne = "";
        for(int i = 0 ; i<str.length() ; i++){
            if(str.charAt(i) != ' ')
            ne = ne+str.charAt(i);
        }
        System.out.println(ne);
    }
}