class Test{
    public static void main(String args[]){
        String str = "progroooamming ";
        char target = 'm';
        int cnt = 0 ;
        for(int i = 0 ; i<str.length() ; i++){
            if(str.charAt(i) == target) cnt++;
        }
        System.out.println(".."+cnt );
        char targe = 'o';
        int ct = str.length() - str.replace(targe+"","").length();
        System.out.println(".."+ct );
    }
}