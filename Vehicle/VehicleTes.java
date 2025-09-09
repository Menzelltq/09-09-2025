package Vehicle;

public class VehicleTes {
    public static void main(String[] args) {
        Vehicle vehicle1 = new Vehicle("Tesla", 30);
        Vehicle vehicle2 = new Vehicle("Honda", 25);

        vehicle1.print();
        System.out.println();
        vehicle2.print();
    }
}
