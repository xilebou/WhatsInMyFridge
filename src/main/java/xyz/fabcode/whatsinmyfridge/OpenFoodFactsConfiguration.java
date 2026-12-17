package xyz.fabcode.whatsinmyfridge;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import xyz.fabcode.whatsinmyfridge.configProperties.OpenFoodFacts;

@Configuration
public class OpenFoodFactsConfiguration {

    private final OpenFoodFacts props;

    @Value("${spring.application.name:WhatsInMyFridge}")
    private String appName;

    @Value("${spring.application.version:0.0.1-SNAPSHOT}")
    private String appVersion;

    public OpenFoodFactsConfiguration(OpenFoodFacts props) {
        this.props = props;
    }

    @Bean
    public RestClient restClient() {
        String contact = (props != null && props.getContactEmail() != null) ? props.getContactEmail() : "contact@example.com";
        return RestClient
                .builder()
                .baseUrl("https://world.openfoodfacts.net")
                .defaultHeader("User-Agent", appName + "/" + appVersion + " (" + contact + ")")
                .build();
    }
}
