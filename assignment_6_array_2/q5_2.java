class Test{
    public static void main (String args[]){
        int a[]={20,10,14,25,48,63,24,15,12};
        int k = 3 , cnt = 0 ; 
        int max = a[0] , min = 0 ;
        for(int i=0 ; i<a.length ; i ++){
            if(a[i]>max) {
                max=a[i];
                cnt ++ ;
            }
            if(cnt == k ) break ;
        }
        for (int i =0 ; i<a.length; i++){
            if(a[i]<min){
                min=a[i];
                cnt++;
            }
            if(cnt == k ) break;
        }
        System.out.println(k + "th largest term "+max +"\t and smallest is "+ min);
    }
}

//Q.6 Sort the array of 0s, 1s, and 2s.
//Q.7 Sub array with given sum