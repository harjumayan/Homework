package inheritance_homework.exercise_3;

public class Car {
    Car(int passengerCount, String engineType){
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    private int passengerCount=2;

    public int getPassengerCount(){
        return passengerCount;
    }

    public void setPassengerCount(int passengerCount) {
        if (passengerCount<2){
            System.out.println("Passenger Count muat be bbbigger than 2");
        }else {
            this.passengerCount = passengerCount;
            System.out.println("Your passenger count is "+passengerCount);
        }
    }

    private String engineType = "";

    public String getEngineType() {
        return engineType;
    }

    public void setEngineType(String engineType) {
        if (engineType.length()!=1){
            System.out.println("Engine type must be a single letter");
        }else {
            this.engineType = engineType;
            System.out.println("Your engine type is '" +engineType+"'");
        }
    }
}
