class Car {
    private int year  ;
    private String brand,model ;
    public void setBrand( String brand){
        this.brand = brand ;
    }
    public void setYear(int year){
        this.year = year ;
    }
    public void setModel( String model){
        this.model =model;

    }
    public void display(){
        System.out.println("modele : "+model);
        System.out.println("year : "+year);
        System.out.println("brand : "+brand);
        }
}
class Test{
    public static void main(String args[]){
        Car obj = new Car() ;
        obj.setYear(2001);
        obj.setModel("mahima");
        obj.setBrand("2000000");
        obj.display();
        
    }}