package org.raoamigos;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

//        Car car = context.getBean(Car.class);
//        car.drive();

//        Engine engine1 = context.getBean(Engine.class);
//        Engine engine2 = context.getBean(Engine.class);
//
//        System.out.println(engine1 == engine2);

        PaymentService paymentService = context.getBean(PaymentService.class);
        paymentService.processPayment();
    }
}
