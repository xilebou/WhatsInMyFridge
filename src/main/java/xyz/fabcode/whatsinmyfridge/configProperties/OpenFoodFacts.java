package xyz.fabcode.whatsinmyfridge.configProperties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@Getter
@Setter
@ConfigurationProperties(prefix = "openfoodfacts")
@ConfigurationPropertiesScan
public class OpenFoodFacts {

    private String contactEmail;

}
