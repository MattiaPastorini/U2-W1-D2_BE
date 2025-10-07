package mattiapastorini.U2_W1_D2_BE.Entities;

public class Pizza extends Menu {
    public Pizza(String name, int calories, double price) {
        super(name, calories, price);
    }

    @Override
    public String toString() {
        return "\nPizza = " + name +
                "\nCalories = " + calories +
                "\nPrice = " + price;
    }
}
