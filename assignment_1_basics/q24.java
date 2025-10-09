class q24{
    public static void main(String args[]){
        double lp = 2000 , bp = 200 ,wp=75, lb = 25 , bb = 10,wb=7.5 , n,co , vp ,vb ;
        vp =lp*bp*wp;
        vb = lb*bb*wb;
        n=vp/vb;
        co=n*900;
        System.out.println("number of brics is "+n+ "/n cost is "+ co);
    }
}