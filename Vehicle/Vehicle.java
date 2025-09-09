package Vehicle;

public class Vehicle {
    String brand;
    int MilesPerGallon;


    //constructor
    public Vehicle(){
        brand = "Toyota";
        MilesPerGallon = 20;
    }
    public Vehicle(String brand, int MilesPerGallon){
        this.brand = brand;
        this.MilesPerGallon = MilesPerGallon;
    }

    //getter
    //setter
    //method
    public void print(){
        System.out.println("Brand: " + brand);
        System.out.println("Miles Per Gallon: " + MilesPerGallon);
    }
}