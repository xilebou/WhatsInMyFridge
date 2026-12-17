package xyz.fabcode.whatsinmyfridge;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import xyz.fabcode.whatsinmyfridge.configProperties.OpenFoodFacts;

@Configuration
public class OpenFoodFactsConfiguration {

    private final OpenFoodFacts props;
    @Value("spring.application.name")
    private String appName;
    @Value("spring.application.version")
    private String appVersion;


    public OpenFoodFactsConfiguration(OpenFoodFacts props) {
        this.props = props;
    }

    @Bean
    public RestClient restClient() {
        return RestClient
                .builder()
                .defaultHeader("User-Agent", appName + "/" + appVersion + " (" + props.getContactEmail() + ")")
                .build();
    }
}
