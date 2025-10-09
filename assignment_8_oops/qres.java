import java.util.ArrayList;
class Reservation {
  ArrayList<Hotel> hotels = new ArrayList<Hotel>();
  ArrayList<Flight> flights =  new ArrayList<Flight>();
  
  public void bookHotel (Hotel h){
    hotels.add(h);
    System.out.println("hotel "+ h.getName() +" bookes sccesfully ");
  }

  public void cancleBooking(Hotel h ){
    hotels.remove(h);
    System.out.println("hotel "+ h.getName() + "cancle succesfully ");
  }

  public void bookFlight (Flight f){
    flights.add(f);
    System.out.println("Flight "+ f.getName() +" bookes sccesfully ");
  }

  public void cancleBooking(Flight f ){
    flighs.remove(f);
    System.out.println("Fligh "+ f.getName() + "cancle succesfully ");
  }
   

   public void searchFlightBooking(String keyword){
    keyword = keyword.toLowerCase();
    boolean flag = false ;
    for(Flight f : flights ){
     if(f.getName().equals(keyword) || f.getPlace().equals(keyword) || f.getDestination().equals(keyword)|| f.getDate().equals(keyword));
         System.out.println("\t result ");
         f.flightDetails();
         flag = true ;
    }
   
  if (!flag) System.out.println("no booking find ");
   }
  
    public void searchHotelBooking(String keyword){
    keyword = keyword.toLowerCase();
    boolean flag = false ;
    for(Hotel h : hotelss ){
     if(h.getName().equals(keyword) || h.getPlace().equals(keyword) ||  f.getDate().equals(keyword));
         System.out.println("\t result ");
         h.hotelDetails();
         flag = true ;
    }
   
  if (!flag)
  System.out.println("no booking find ");
   } 

   public void displayAllBookings (){
    Sytem.out.println("following are all bookings ");

    for (Hotel h : hotels )
    h.hotelDetails();

    for (Flight f : flights )
    f.flightDetails();
   }
}
class Hotel {
    private String name ;
    private String date ;
    private String place ;

    public Hotel(){};
    public Hotel(String name , String date , String place){
        this.name = name.toLowerCase() ;
        this.date = date.toLowerCase() ;
        this.place = place.toLowerCase() ;
    }

     public void getName( ){
        System.out.println("name : "+name);
     }

     public void getDate( ){
        System.out.println("date : "+date);
     }

     public void getPlace( ){
        System.out.println("place : "+place);
     }
     
     public void hotelDetails(){
        System.out.println("hotel : "+name + "\t city : "+place + "\t date : "+date);
     }
}

class Flight {
    private String name ;
    private String palce ;
    private String destination ;
    private String date ;

    public Flight(){};

    public Flight(String name , String place ,String destination , String date){
        this.name = name.toLowerCase() ;
        this.place = place.toLowerCase();
        this.destination = destination.toLowerCase();
        this.date = date ;
    }

    public void getName(){
        System.out.println("name  : "+name);
    }

    public void getDate( ){
        System.out.println("date : "+date);
     }

    public void getDestination( ){
        System.out.println("destination : "+destination);
     }

    public void flightDetails(){
        System.out.println("flight : "+name +"\t city : "+place +"\t Detination : "+destination + "\t date : "+date);
    }
}

class Test {
    public static void main(String args[]){

        Hotel h1 = new Hotel("om","22/3/2025","indore");
        Hotel h2 = new Hotel("kk","23/12/2322","gujrat");

        Flight f1 = new Flight("air india ","indore","pune","21/5/2025");
        Flight f2 =  new Flight("amrid","delhi","indore","21/4/2023");

        Reservation res = new Reservation();

        res.bookHotel(h1);
        res.bookHotel(h2);

        res.bookFlight(f1);
        res.bookFlight(f2);

       res.displayAllBookings();

       res.searchFlightBooking("Air india ");
       res.searchHotelBooking("om");
    }
}