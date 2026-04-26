public class BaconDecorator extends FoodDecorator {

    public BaconDecorator(Food food) {
        super(food);
    }

    public String getDescription() {
        return food.getDescription() + ", Bacon";
    }

    public double getCost() {
        return food.getCost() + 3.0;
    }
}