package vehicles;

import contracts.Serviceable;

public class car extends Vehicle implements Serviceable {

    private int seatCount;

    public car(String brand, String model, int year, int seats) {
        super(brand, model, year);
        this.seatCount = seats;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Seats: " + seatCount);
    }

    @Override
    public void moveForward() {
        System.out.println(brand + " " + model + " moves forward");
    }

    @Override
    public void moveBackwards() {
        System.out.println(brand + " " + model + " moves backwards");
    }

    @Override
    public void moveLeft() {
        System.out.println(brand + " " + model + " moves left");
    }

    @Override
    public void moveRight() {
        System.out.println(brand + " " + model + " moves right");
    }

    @Override
    public void service() {
        System.out.println("Car: check oil and brakes.");
    }
}
