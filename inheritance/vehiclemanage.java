package inheritance;
import java.util.*;
class Vehicle
{
    String brand,model;
    int year;
    Vehicle(String brand,String model,int year)
    {
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
    void display()
    {
        System.out.println("Brand: "+brand+" Model: "+model+" Year: "+year);
    }
}
class Car extends Vehicle
{
    int doors;
    int fueleff;
    Car(String b,String m,int y,int doors,int fuelEff)
    {
        super(b,m,y);
        this.doors=doors;
        this.fueleff=fueleff;
    }
    void display()
    {
        super.display();
        System.out.println("doors: "+doors+" fueleff"+fueleff);
    }
}
class Truck extends Vehicle
{
    int loadcapacity;
    Truck(String b,String m,int y,int loadcapacity)
    {
        super(b,m,y);
        this.loadcapacity=loadcapacity;
    }
    void display()
    {
        super.display();
        System.out.println("loadcapacity:"+loadcapacity);
    }
}
class Bike extends Vehicle
{
    String type;
    Bike(String b,String m,int y,String type)
    {
        super(b,m,y);
        this.type=type;
    }
    void display()
    {
        super.display();
        System.out.println("Type: "+type);
    }
}
public class vehiclemanage 
{
    public static void main(String[] args) 
    {
        Car c=new Car("Toyota","Camry",2020,4,18);
        Truck t=new Truck("Volvo","Fh16",2021,20);
        Bike b=new Bike("Yamaha","R15",2021,"Sports");
        c.display();
        t.display();
        b.display();
    }
}
