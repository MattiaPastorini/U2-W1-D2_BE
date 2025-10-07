package mattiapastorini.U2_W1_D2_BE;

import mattiapastorini.U2_W1_D2_BE.Entities.*;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class U2W1D2BeApplication {

    public static void main(String[] args) {
        SpringApplication.run(U2W1D2BeApplication.class, args);

        AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(U2W1D2BeApplication.class);

        System.out.println("\n--- FULL MENU ---");

        System.out.println("\n ---PIZZA:---");
        Pizza p1 = ctx.getBean("PizzaMargherita", Pizza.class);
        Pizza p2 = ctx.getBean("HawaiianPizza", Pizza.class);
        Pizza p3 = ctx.getBean("SalamiPizza", Pizza.class);
        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);

        System.out.println("\n ---TOPPINGS:---");
        Toppings t1 = ctx.getBean("Cheese", Toppings.class);
        Toppings t2 = ctx.getBean("Ham", Toppings.class);
        Toppings t3 = ctx.getBean("Onions", Toppings.class);
        Toppings t4 = ctx.getBean("Pineapple", Toppings.class);
        Toppings t5 = ctx.getBean("Salami", Toppings.class);
        System.out.println(t1);
        System.out.println(t2);
        System.out.println(t3);
        System.out.println(t4);
        System.out.println(t5);

        System.out.println("\n ---DRINKS:---");
        Drinks d1 = ctx.getBean("Lemonade", Drinks.class);
        Drinks d2 = ctx.getBean("Water", Drinks.class);
        Drinks d3 = ctx.getBean("Wine", Drinks.class);
        System.out.println(d1);
        System.out.println(d2);
        System.out.println(d3);
    }


}

