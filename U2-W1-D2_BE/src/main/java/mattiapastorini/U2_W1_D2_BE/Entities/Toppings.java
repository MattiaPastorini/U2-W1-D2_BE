package mattiapastorini.U2_W1_D2_BE.Entities;

public class Toppings extends Menu {
    public Toppings(String name, int calories, double price) {
        super(name, calories, price);
    }

    @Override
    public String toString() {
        return "\nTopping = " + name +
                "\nCalories = " + calories +
                "\nPrice = " + price;
    }
}
