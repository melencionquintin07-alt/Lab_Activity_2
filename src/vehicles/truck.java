package vehicles;

import contracts.Serviceable;

public class truck extends Vehicle implements Serviceable {

    private int wheelCount;

    public truck(String brand, String model, int year, int wheels) {
        super(brand, model, year);
        this.wheelCount = wheels;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Number of Wheels: " + wheelCount);
    }

    @Override
    public void moveForward() {
        move("forward");
    }

    @Override
    public void moveBackwards() {
        move("backwards");
    }

    @Override
    public void moveLeft() {
        move("left");
    }

    @Override
    public void moveRight() {
        move("right");
    }

    private void move(String direction) {
        System.out.println(getBrand() + " " + getModel() + " moves " + direction);
    }

    @Override
    public void service() {
        System.out.println("Truck: inspect cargo brakes.");
    }
}
