class qq4{
    public static void main(String args[]){
        int a=23,b=30,c,a2=56,b2=22,c2;
        System.out.println("a2 = "+a2);
        System.out.println("b2 = "+b2);
        c2=a2;
        a2=b2;
        b2=c2;
        System.out.println("a2 = "+a2);
        System.out.println("b2 = "+b2);
        System.out.println("a = "+a);
        System.out.println("b = "+b);
        a = a + b ;
        b = a - b ;
        a = a - b ;
        System.out.println("a = "+a);
        System.out.println("b = "+b);
    }
}