package mattiapastorini.U2_W1_D2_BE;

import mattiapastorini.U2_W1_D2_BE.Entities.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConfigClass {
//    Questa classe conterrà un elenco di tutti gli oggetti di cui avrò bisogno all'avvio dell'applicazione (BEANS)
//    Quindi all'interno di questa classe dovrò scrivere una serie di "istruzioni" su come voglio che essi vengano creati
//    Ogni Bean sarà un oggetto gestito da Spring
//    Per creare un Bean basterà aggiungere un metodo annotandolo con @Bean


    // PIZZAS
    @Bean(name = "PizzaMargherita")
    public Pizza getPizzaMargherita() {
        return new Pizza("Margherita", 1104, 4.99);
    }

    @Bean(name = "HawaiianPizza")
    public Pizza getHawaiianPizza() {
        return new Pizza("Hawaiian", 1024, 6.49);
    }

    @Bean(name = "SalamiPizza")
    public Pizza getSalamiPizza() {
        return new Pizza("Salami", 1160, 5.99);
    }

    // TOPPINGS
    @Bean(name = "Cheese")
    public Toppings getCheese() {
        return new Toppings("Cheese", 92, 0.69);
    }

    @Bean(name = "Ham")
    public Toppings getHam() {
        return new Toppings("Ham", 35, 0.99);
    }

    @Bean(name = "Onions")
    public Toppings getOnions() {
        return new Toppings("Onions", 22, 0.69);
    }

    @Bean(name = "Pineapple")
    public Toppings getPineapple() {
        return new Toppings("Pineapple", 24, 0.79);
    }

    @Bean(name = "Salami")
    public Toppings getSalami() {
        return new Toppings("Salami", 92, 0.69);
    }

    // DRINKS
    @Bean(name = "Lemonade")
    public Drinks getLemonade() {
        return new Drinks("Lemonade (0.33l)", 128, 1.29);
    }

    @Bean(name = "Water")
    public Drinks getWater() {
        return new Drinks("Water (0.5l)", 0, 1.29);
    }

    @Bean(name = "Wine")
    public Drinks getWine() {
        return new Drinks("Wine", 607, 7.49);
    }
}


