import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        Vehicle car = new Car("Toyota", "Camry", 200, 50.0);

        Motorcycle motorcycle = new Motorcycle("Honda", "CBR500R", 100, 0.30);

        Rental rental01 = new Rental(car, 5);
    
        Rental rental02 = new Rental(motorcycle, 3);

        List<Rental> rentals = new ArrayList<>();
        rentals.add(rental01);
        rentals.add(rental02);

        for (Rental rental : rentals) {
            System.out.println("Vehicle: " + rental.getVehicle().getBrand());
            System.out.println("Rental Days: " + rental.getDays());
            System.out.println("Total Cost: $" + rental.calculateTotalCost());
            System.out.println();
        }
     
    }
}
