/*"1,2,3,4,5,6,7,8,9,10"*/
class Test{
    public  static void main(String args[]){
        String s1 = " 1,2,3,4,5,6,7,8";
        String str[] = s1.split(",");
        int sum =0 ;
        for(int i=0 ; i<str.length ; i++){
             sum = sum + Integer.parseInt(str[i].trim()); 
        }
        System.out.println("sum : "+sum);
    }
}