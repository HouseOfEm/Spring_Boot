package com.codewithmosh.store;
import com.codewithmosh.store.User;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class StoreApplication {

    static void main(String[] args) {
        //ApplicationContext is IOC container, context is the object, has a method called getBean
        //Instead of creating objects and injecting dependencies, Spring takes over that for us

        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);
        var userService = context.getBean(UserService.class);
       userService.registerUser(new User(1L, "mosh@codewithmosh.com", "123456", "HouseOfEm"));



//        var resource = context.getBean(HeavyResource.class);
//        var orderService = context.getBean(OrderService.class);
//        orderService.placeOrder();
//        context.close();

//        ApplicationContext context2 = SpringApplication.run(StoreApplication.class, args);
//        var manager = context2.getBean(NotificationManager.class);
//        manager.sendNotification("This is a test.");
    }

}
