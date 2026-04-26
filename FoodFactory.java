public class FoodFactory {

    public static Food createFood(String type) {

        switch (type.toLowerCase()) {
            case "pizza":
                return new Pizza();
            case "burger":
                return new Burger();
            default:
                throw new IllegalArgumentException("Unknown food type");
        }
    }
}