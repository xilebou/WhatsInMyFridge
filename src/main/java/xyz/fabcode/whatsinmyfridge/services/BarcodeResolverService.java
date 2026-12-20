package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientInformationDTO;
import xyz.fabcode.whatsinmyfridge.data.dtos.mappers.IngredientMapper;
import xyz.fabcode.whatsinmyfridge.services.exceptions.ApiLimitException;

import java.util.concurrent.TimeUnit;

@Service
public class BarcodeResolverService {
    public static final int API_WAIT_TIME_MINUTE = 1;
    public static final int API_MAX_SEARCH_REQUESTS = 10;
    private final IngredientMapper ingredientMapper;

    private int searchRequestsDone;
    private int getRequestsDone;

    @Qualifier("off")
    private final RestClient restClient;

    public BarcodeResolverService(@Qualifier("off") RestClient restClient, IngredientMapper ingredientMapper) {
        this.restClient = restClient;
        this.ingredientMapper = ingredientMapper;
    }

    public IngredientDTO resolveBarcode(String barcode) throws ApiLimitException {
        if (searchRequestsDone >= API_MAX_SEARCH_REQUESTS)
            throw new ApiLimitException("You have reached the limit for search requests, wait " + API_WAIT_TIME_MINUTE + " minutes");
        searchRequestsDone += 1;
        try {
            return ingredientMapper.mapToDto(restClient.get()
                    .uri("/api/v3/product/{barcode}", barcode)
                    .retrieve()
                    .body(IngredientInformationDTO.class));
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }


    @Scheduled(timeUnit = TimeUnit.MINUTES, fixedDelay = API_WAIT_TIME_MINUTE)
    private void resetApiUsage() {
        searchRequestsDone = 0;
        getRequestsDone = 0;
    }
}
