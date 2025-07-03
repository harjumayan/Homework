public class Car {
    String model;
    String modelNumber;
    String color;
    int currentSpeed=0;
    boolean isEngineStart=false;

    void stopEngine(){
        isEngineStart=false;
    }
    void startEngine(){
        isEngineStart=true;
    }
}
