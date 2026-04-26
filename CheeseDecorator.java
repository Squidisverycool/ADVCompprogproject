public class CheeseDecorator extends FoodDecorator {

    public CheeseDecorator(Food food) {
        super(food);
    }

    public String getDescription() {
        return food.getDescription() + ", Cheese";
    }

    public double getCost() {
        return food.getCost() + 2.0;
    }
}