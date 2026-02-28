package org.raoamigos;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//        This is the xml way
//        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");
//
//        Car car = context.getBean("car", Car.class);
//        car.drive();

//        This is the  modern annotation way
//        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
//        Car car = context.getBean(Car.class);
//        car.drive();

//        Java Based Configuration

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Company company = context.getBean(Company.class);
        company.printEmployee();

    }
}
