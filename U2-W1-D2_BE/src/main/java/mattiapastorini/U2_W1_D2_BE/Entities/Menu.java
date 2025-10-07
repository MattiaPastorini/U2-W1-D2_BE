package mattiapastorini.U2_W1_D2_BE.Entities;

public abstract class Menu {
    protected String name;
    protected int calories;
    protected double price;

    public Menu(String name, int calories, double price) {
        this.name = name;
        this.calories = calories;
        this.price = price;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getCalories() {
        return calories;
    }

    public double getPrice() {
        return price;
    }

}
