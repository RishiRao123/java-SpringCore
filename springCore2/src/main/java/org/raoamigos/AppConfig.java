package org.raoamigos;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public PaymentService creditCardPaymentService(){
        return new CreditCardPayment();
    }

    @Bean
    public PaymentService upiPaymentService() {
        return new UPIPayment();
    }

    @Bean
    public CheckOutService checkOutService(){
        return new CheckOutService(upiPaymentService());
    }

    @Bean
    public ReportService excelReportService(){
        return new ExcelReportService();
    }

    @Bean
    public ReportService pdfRepotService() {
        return new PDFReportService();
    }

    @Bean
    public ReportController reportController() {
        return new ReportController(pdfRepotService());
    }

}
