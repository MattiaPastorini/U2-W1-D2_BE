package mattiapastorini.U2_W1_D2_BE.Entities;

public class Drinks extends Menu {
    public Drinks(String name, int calories, double price) {
        super(name, calories, price);
    }

    @Override
    public String toString() {
        return "\nDrinks = " + name +
                "\nCalories = " + calories +
                "\nPrice = " + price;
    }
}
