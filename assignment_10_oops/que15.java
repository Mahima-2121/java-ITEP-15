/*15) Create a class MathOperation containing method ‘multiply’ to calculate multiplication of following arguments.
two integers
three float
all elements of array
one double and one integer*/

class MathOperation{
    public double multiply(int x , int y ){
        return (double)x*y;
    }
    public double multiply(float f1, float f2){
        return (double)f1*f2;
            }
    public double multiply(double d1 , int x ){
        return (double)d1*x;
    }
    public double multiply(int x[]){
        double sum  = 0 ;
        for(int i = 0 ; i < x.length ; i++){
            sum = (double)(sum + x[i]);
        }
        return sum ;
    }
}
class Test{
    public static void main(String args[]){
        int l[]={20,30,40};
        MathOperation m1 = new MathOperation();
        double result1 = m1.multiply(7,4);
        double result2 = m1.multiply(7.4f,5.4f);
        double result3 = m1.multiply(4.0,5);
        double result4 = m1.multiply(l);
        System.out.println(result1+"\t"+result2+"\t"+result3+"\t"+result4+"\t");
    }
}