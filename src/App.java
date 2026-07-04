public class App {
    public static void main(String[] args) throws Exception {
        Vehicle car = new Car("Toyota", "Camry", 200, 50.0);

        Rental rental = new Rental(car, 5);
        double totalCost = rental.calculateTotalCost(0.5);
        System.out.println("Total rental cost: $ " + totalCost);
    }
}
