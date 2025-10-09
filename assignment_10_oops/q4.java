class Test {
    public static void main(String args[]){
        int a[]= {3,4,5,6,7,8,9};
        int a2[]= new int[a.length];
        int j = 0;
        for (int i=a.length-1 ;i >= 0;i--){
            a2[j]=a[i];
            j++;
        }
        System.out.println("reversed array ");
        for (int i =  0 ; i<a.length; i++){
            System.out.println(a2[i]);
        }
    }
}