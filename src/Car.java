/**
 * CLASS:
 * A class is a blueprint/template that defines what an object will have (fields)
 * and what it can do (methods). This file defines the Car class.
 */
public class Car {

    // Fields (data) describe what each Car object will store.
    private String make;
    private String model;
    private int year;

    /**
     * Constructor:
     * Used to create (instantiate) objects from this class.
     */
    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    // Method (behavior): something a Car object can do.
    public void displayInfo() {
        System.out.println(year + " " + make + " " + model);
    }

    // Another behavior method: updates the state (data) of an object.
    public void repaint(String newMake) {
        this.make = newMake;
    }
}
