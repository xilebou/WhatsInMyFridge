package xyz.fabcode.whatsinmyfridge;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan("xyz.fabcode.whatsinmyfridge.configProperties")
public class WhatsInMyFridgeApplication {

    public static void main(String[] args) {
        SpringApplication.run(WhatsInMyFridgeApplication.class, args);
    }

}
