package vehicles;

public abstract class Vehicle {

    private static final int YEAR_NOW = 2026;
    private static final int MIN_YEAR = 1886;

    protected String brand;
    protected String model;
    private int manufactureYear;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;

        if (!setYear(year)) {
            manufactureYear = YEAR_NOW;
        }
    }
    
    public abstract void moveForward();
    public abstract void moveBackwards();
    public abstract void moveLeft();
    public abstract void moveRight();

    
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Year: " + manufactureYear);
    }

    
    public int calculateAge() {
        return YEAR_NOW - manufactureYear;
    }

    
    public boolean isVintage() {
        return calculateAge() > 25;
    }

    
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    public int getYear() {
        return manufactureYear;
    }

    
    public boolean setYear(int year) {
        if (year < MIN_YEAR || year > YEAR_NOW) {
            return false;
        }

        manufactureYear = year;
        return true;
    }
}
