package inheritance_homework.exercise_3;

public class Truck extends Car {
    Truck(){
        super(5,"h");
        setCapacity(5);
        System.out.println("Your car's capacity is "+getCapacity());
    }
    private int capacity;

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public static void main(String[] args) {
        Truck truck = new Truck();
    }
}
