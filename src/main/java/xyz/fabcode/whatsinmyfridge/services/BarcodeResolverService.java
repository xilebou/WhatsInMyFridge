package xyz.fabcode.whatsinmyfridge.services;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import xyz.fabcode.whatsinmyfridge.data.dtos.IngredientInformationDTO;
import xyz.fabcode.whatsinmyfridge.services.exceptions.ApiLimitException;

import java.util.concurrent.TimeUnit;

@Service
public class BarcodeResolverService {
    public static final int API_WAIT_TIME_MINUTE = 1;
    public static final int API_MAX_SEARCH_REQUESTS = 10;

    private int searchRequestsDone;
    private int getRequestsDone;

    private final RestClient restClient;

    public BarcodeResolverService(RestClient restClient) {
        this.restClient = restClient;
    }

    public IngredientInformationDTO resolveBarcode(String barcode) throws ApiLimitException {
        if (searchRequestsDone >= API_MAX_SEARCH_REQUESTS) throw new ApiLimitException("You have reached the limit for search requests, wait " + API_WAIT_TIME_MINUTE + " minutes");
        searchRequestsDone += 1;
        return null;
    }


    @Scheduled(timeUnit = TimeUnit.MINUTES, fixedDelay = API_WAIT_TIME_MINUTE)
    private void resetApiUsage() {
        searchRequestsDone = 0;
        getRequestsDone = 0;
    }
}
