class Operation{
    private int n ;
    public void setN(int n ){
        this.n = n;
    }
    public boolean isOdd(){
        if( n%2 == 0 )
         return true;
         return false ;
    }
    public boolean isEven(){
        if(n%2 != 0)
        return true;
        return false;
    }
    public boolean isPrime(){
        for(int i = 2 ; i <= n/2 ; i++){
            if(n%i == 0)
            return false ;
            if(n<2)
            return false ;
        }
        return true ;
    }
}