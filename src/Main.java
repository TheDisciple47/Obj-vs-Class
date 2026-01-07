/**
 * This program demonstrates the difference between:
 * - a CLASS (Car): the blueprint/template
 * - OBJECTS (car1, car2): real instances created from the class
 */
public class Main {
    public static void main(String[] args) {

        // OBJECTS:
        // car1 and car2 are objects (instances) created from the Car class.
        Car car1 = new Car("Toyota", "Corolla", 2020);
        Car car2 = new Car("Honda", "Civic", 2022);

        // Even though both objects come from the same class,
        // they can store different data.
        System.out.println("Car 1 info:");
        car1.displayInfo();

        System.out.println("Car 2 info:");
        car2.displayInfo();

        // Changing one object does NOT automatically change the other object
        // because each object has its own stored data in memory.
        System.out.println("\nUpdating car1 only...\n");
        car1.repaint("Lexus"); // modifies only car1's make

        System.out.println("Car 1 info after update:");
        car1.displayInfo();

        System.out.println("Car 2 info remains the same:");
        car2.displayInfo();
    }
}
