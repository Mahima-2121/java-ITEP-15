class Test{
    public static void main(String args[]){
       
        String str = "Java programming language";
        int max = 0 ;
        String str2 = "";
        String words[] = str.split(" ");
        for(String word : words){
           if (max < word.length()) {max = word.length(); 
           str2 = word ;
           }
        }
        System.out.println(str2);
    }
}