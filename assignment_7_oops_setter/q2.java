class Library{
    private int price ;
     private String title , author ;
    public void setTitle(String title){
        this.title = title ;
    }
    public void setAtuthor(String author){
        this.author= author;
    }
    public void setPrice(int price){
        this.price = price ;
    }
    public void display(){
         System.out.println("Author  : "+author);
        System.out.println("price : "+price);
        System.out.println("title : "+title);
        }
}
class Test{
    public static void main(String args[]){
        Library obj = new Library() ;
        obj.setPrice(2001);
        obj.setTitle("mahima");
        obj.setAtuthor("BK singh");
        obj.display();
        
    }
}
    
