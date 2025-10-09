class Movei {
    private String name ;
    private String gener ;
    private int rating ;
    public Movei(){};
    public Movei(String name , String gener , int rating){
        this.name = name;
        this.gener=gener;
        this.rating=rating;
    }
    public boolean isHit(){
        if(rating >= 8 )
        return true ;
        else
        return false;
    }
    public void display(){
        if (isHit())
        System.out.println("movie is hit ");
        else 
        System.out.println("monei is not hit ");
    }
}
class Test{
    public static void main (String... args){
        Movei m1 = new Movei("sita rammam ","romentic",9);
        m1.display();
    }
}