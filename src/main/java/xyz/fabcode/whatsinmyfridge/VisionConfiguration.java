package xyz.fabcode.whatsinmyfridge;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.web.client.RestClient;
import xyz.fabcode.whatsinmyfridge.configProperties.Vision;

@Configuration
public class VisionConfiguration {
    @Bean
    public RestClient visionClient(Vision vision) {
        return RestClient.builder()
                .baseUrl(vision.getApiUrl())
                .build();
    }
}
