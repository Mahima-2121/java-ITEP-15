class Test{
    static public  void main(String... args){
        String s1 = "hello"; 
        String s2 = new StringBuilder(s1).reverse().toString();
        System.out.println(s2);
    }
}