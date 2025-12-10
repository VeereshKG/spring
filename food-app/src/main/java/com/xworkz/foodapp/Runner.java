package com.xworkz.foodapp;

import com.xworkz.foodapp.config.FoodConfiguration;
import com.xworkz.foodapp.food.*;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Runner {

    public static void main(String[] args) {
        System.out.println("main started");

        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(FoodConfiguration.class);
        Food food = applicationContext.getBean(Food.class);
        food.setName("biryani");
        food.setPrice(250.0);
        System.out.println(food);

        Upma upma = applicationContext.getBean(Upma.class);
        upma.setFlavor("normal");
        upma.setPrice(25.0);
        System.out.println(upma);

        Avalakki avalakki = applicationContext.getBean(Avalakki.class);
        avalakki.setPrice(50.0);
        System.out.println(avalakki);


        Burger burger = applicationContext.getBean(Burger.class);
        System.out.println(burger);

        Bag bag = applicationContext.getBean(Bag.class);
        bag.setId(1);
        bag.setBrand("wrong");
        System.out.println(bag);

        Banner banner = applicationContext.getBean(Banner.class);
        banner.setId(1);
        banner.setBannerName("RajuBanner");
        System.out.println(banner);

        Cabel cabel = applicationContext.getBean(Cabel.class);
        cabel.setId(2);
        cabel.setSizeInMeters("10m");
        System.out.println(cabel);

        Dosa dosa = applicationContext.getBean(Dosa.class);
        dosa.setVariety("masalDosa");
        dosa.setPrice(45.0);
        System.out.println(dosa);

        Fan fan = applicationContext.getBean(Fan.class);
        fan.setId(5);
        fan.setBrand("Crompta");
        System.out.println(fan);

        Fridge fridge = applicationContext.getBean(Fridge.class);
        fridge.setId(8);
        fridge.setBrand("samsung");
        System.out.println(fridge);

        FriedRice friedRice = applicationContext.getBean(FriedRice.class);
        friedRice.setName("chickenFriedRice");
        friedRice.setPrice(80.0);
        System.out.println(friedRice);

        Idli idli = applicationContext.getBean(Idli.class);
        idli.setType("palateIdle");
        idli.setPrice(10.0);
        System.out.println(idli);

        Internet internet = applicationContext.getBean(Internet.class);
        internet.setId(1);
        internet.setName("jio");
        System.out.println(internet);

        Kharabath kharabath = applicationContext.getBean(Kharabath.class);
        kharabath.setSpicy(false);
        kharabath.setPrice(50.0);
        System.out.println(kharabath);

        Laptop laptop = applicationContext.getBean(Laptop.class);
        laptop.setId(4);
        laptop.setBrand("hp");
        System.out.println(laptop);

        MasalaDosa masalaDosa = applicationContext.getBean(MasalaDosa.class);
        masalaDosa.setCrispy(true);
        masalaDosa.setPrice(50.0);
        System.out.println(masalaDosa);

        Mobile mobile = applicationContext.getBean(Mobile.class);
        mobile.setId(4);
        mobile.setBrand("samsung");
        System.out.println(mobile);

        Paratha paratha = applicationContext.getBean(Paratha.class);
        paratha.setId(5);
        paratha.setPrice(80.0);
        System.out.println(paratha);

        Pasta pasta = applicationContext.getBean(Pasta.class);
        pasta.setName("RedSauc Pasta");
        pasta.setPrice(85.0);
        System.out.println(pasta);

        Pizza pizza = applicationContext.getBean(Pizza.class);
        pizza.setName("corn");
        pizza.setPrice(99.0);
        System.out.println(pizza);

        Pongal pongal = applicationContext.getBean(Pongal.class);
        pongal.setName("sweet");
        pongal.setPrice(150.0);
        System.out.println(pongal);

        Projector projector = applicationContext.getBean(Projector.class);
        projector.setId(1);
        projector.setBrand("Epson");
        System.out.println(projector);

        Puri puri = applicationContext.getBean(Puri.class);
        puri.setCount(3);
        puri.setPrice(30.0);
        System.out.println(puri);

        Rice rice = applicationContext.getBean(Rice.class);
        rice.setType("basmati");
        rice.setPrice(60.0);
        System.out.println(rice);

        Sandwich sandwich = applicationContext.getBean(Sandwich.class);
        sandwich.setName("chessSandwich");
        sandwich.setPrice(65.0);
        System.out.println(sandwich);

       Switch aSwitch = applicationContext.getBean(Switch.class);
       aSwitch.setId(1);
       aSwitch.setNoOfSwitchs(5);
        System.out.println(aSwitch);

        Tv tv = applicationContext.getBean(Tv.class);
        tv.setId(1);
        tv  .setName("LG");
        System.out.println(tv);

        Vada vada = applicationContext.getBean(Vada.class);
        vada.setPrice(35.0);
        vada.setName("maslaVada");
        System.out.println(vada);

        Vadapav vadapav = applicationContext.getBean(Vadapav.class);
        vadapav.setId(1);
        vadapav.setType("normal");

        Watch watch = applicationContext.getBean(Watch.class);
        watch.setId(1);
        watch.setBrand("sonata");
        System.out.println(watch);
        System.out.println("main ended");
    }
}
