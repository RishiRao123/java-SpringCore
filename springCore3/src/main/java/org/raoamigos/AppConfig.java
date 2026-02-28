package org.raoamigos;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "org.raoamigos")
public class AppConfig {

    @Bean
    public PaymentClient paymentClient() {
        return new PaymentClient("RAO56895");
    }
}
