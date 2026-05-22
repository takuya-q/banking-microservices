package rates;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class RatesApp {
    public static void main(String[] args) {
        SpringApplication.run(RatesApp.class, args);
    }
}