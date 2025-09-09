package Vehicle;

public class carr {
    String numDoors;
    Boolean isElectric;

    public carr(){
        numDoors = "4";
        isElectric = false;
    }

    public carr(String D, Boolean E){
        this.numDoors = D;
        this.isElectric = E;
    }

    public void Print(){
        System.out.println("Number of Doors: " + numDoors);
        System.out.println("Is Electric: " + isElectric);
    }

}
