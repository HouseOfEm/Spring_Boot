package com.codewithmosh.store;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

//To tell Spring to configure beans (objects it should manage for us), use annotation @Component or @Service
//Component annotation is used for utility classes and service annotation for classes that contain
//business logic
//Service
public class OrderService {
    private PaymentService paymentService;

//    @Autowired
    //Autowired annotation is only necessary if using multiple constructors
    public OrderService(PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("OrderService created");
    }
    @PostConstruct
    public void init(){
    System.out.println("OrderService PostConstruct");
}
    @PreDestroy
    public void cleanup(){
        System.out.println("OrderService PreDestroy");
    }
    public void placeOrder(){
        paymentService.processPayment( 10);

    }
    public void setPaymentService(PaymentService paymentService) {
        this.paymentService = paymentService;
    }
}
