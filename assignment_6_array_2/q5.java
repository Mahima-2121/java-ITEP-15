class Test {
    public static void main (String args[]){
        int a[] = {0,0,1,2,1,0,1,5,5,0,2,4,0,1,2};
        int tart = 0 , cnt = 0  ;
        for (int element:a){
             if(element==tart) cnt++ ; 
        }
        System.out.println("occurnens of "+tart +" is "+cnt);
    }
}