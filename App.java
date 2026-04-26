public class App {

    public static void main(String[] args) {

        System.out.println("=== RESTAURANT ORDER SYSTEM ===\n");

        // Factory Pattern
        Food pizza = FoodFactory.createFood("pizza");
        Food burger = FoodFactory.createFood("burger");

        // Decorator Pattern
        pizza = new CheeseDecorator(pizza);
        pizza = new BaconDecorator(pizza);

        burger = new BaconDecorator(burger);

        // Show orders
        System.out.println("Order 1: " + pizza.getDescription());
        System.out.println("Cost: $" + pizza.getCost());

        System.out.println("\nOrder 2: " + burger.getDescription());
        System.out.println("Cost: $" + burger.getCost());

        // Observer Pattern
        Order order = new Order();
        Customer c1 = new Customer("Alice");
        Customer c2 = new Customer("Bob");

        order.attach(c1);
        order.attach(c2);

        System.out.println("\n--- Order Status Updates ---");

        order.setStatus("Preparing");
        order.setStatus("Cooking");
        order.setStatus("Ready");

        System.out.println("\n=== END OF DEMO ===");
    }
}