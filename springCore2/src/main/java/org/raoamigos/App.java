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

        CheckOutService checkOutService = context.getBean(CheckOutService.class);
        checkOutService.checkOut(500);

        ReportController reportController = context.getBean(ReportController.class);
        reportController.generateReport();

    }
}
