/*You are building a transportation system for a logistics company.

Requirements:

Every Vehicle should have:

a registration number,

a method to start,

a method to stop.

Some vehicles run on Fuel (like Car, Truck), while others run on Electricity (like ElectricBike, ElectricCar).

Create an interface Chargeable that forces all electric vehicles to implement:

chargeBattery() method.

Create an abstract class Vehicle that:

Stores the registration number.

Has abstract methods start() and stop().

Has a concrete method displayInfo() to show vehicle details.

Create subclasses:

Car (inherits from Vehicle) → Fuel based.

Truck (inherits from Vehicle) → Fuel based.

ElectricBike (inherits from Vehicle and implements Chargeable).

ElectricCar (inherits from Vehicle and implements Chargeable).

In the main class (TransportSystem),

Create objects of all types of vehicles.
Expected Output Example
Car KA01AB1234 starting with petrol engine...
Car KA01AB1234 stopped.
Truck KA02XY9876 starting with diesel engine...
Truck KA02XY9876 stopped.
Electric Bike KA03EL5678 starting silently...
Electric Bike KA03EL5678 battery charging...
Electric Bike KA03EL5678 stopped.
Electric Car KA04EV4321 starting silently...
Electric Car KA04EV4321 battery charging...
Electric Car KA04EV4321 stopped.*/

interface Chargeable{
    String chargeBattery ();

}
abstract class Vehicle{
     public Vehicle(){};
    abstract public String registrationNumber();
    abstract public String start();
    abstract public String stop();
    abstract public void displayInfo();
}
class Car extends Vehicle  {
     public Car(){};
     public String registrationNumber(){
        return ("car  DX22S20 ");
     }
     public String start(){
        return (" starting with petrol engine...");
     }
     public String stop(){
        return (" stoped ");
     }
    public void displayInfo(){
        System.out.println(registrationNumber() + start()+"\n"+ registrationNumber() +stop());
    }
}
class Truck extends Vehicle{
    public Truck (){};
    public String registrationNumber(){
        return ("truck DX33CV10 ");
    }
    public String start (){
        return (" starting with diesel... ");
    }
    public String stop(){
        return (" stoped ");
    }
    public void displayInfo(){
        System.out.println(registrationNumber() + start()+"\n"+ registrationNumber() +stop());
    }
}
class ElectricBike extends Vehicle implements Chargeable{
    public ElectricBike(){};
    public String registrationNumber(){
        return ("electricbike KA03El56778 ");
    }
    public String start(){
        return ("starting silently...");
    }
    public String stop(){
        return (registrationNumber()+" stoped ");
    }
    public String chargeBattery(){
        return("electric Bike  "+registrationNumber()+" battery chsrging ");
    }
     public void displayInfo(){
        System.out.println(registrationNumber() + start() +"\n"+ chargeBattery() + "\n"+ stop());
    }
}
class ElectricCar extends Vehicle implements Chargeable{
    public ElectricCar(){};
    public String registrationNumber(){
        return ("electric car KA03El56778 ");
    }
    public String start(){
        return ("starting silently...");
    }
    public String stop(){
        return (registrationNumber()+" stoped ");
    }
    public String chargeBattery(){
        return("electric car  "+registrationNumber()+" battery chsrging ");
    }
     public void displayInfo(){
        System.out.println(registrationNumber() + start()+"\n" + chargeBattery() + "\n "+stop());
    }
}
class Test {
    public static void main(String args[]){
        Car c1 = new Car();
        c1.displayInfo();
        Truck t1 = new Truck();
        t1.displayInfo();
        ElectricBike eb1 = new ElectricBike();
        eb1.displayInfo();
        ElectricCar ec1 = new ElectricCar ();
        ec1.displayInfo();

    }
}