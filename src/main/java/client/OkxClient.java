package client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class OkxClient {

    private final RestTemplate restTemplate = new RestTemplate();

    private static final String URL =
            "https://www.okx.com/api/v5/market/tickers?instType=SPOT";

    public JsonNode fetchTickers() {

        return restTemplate.getForObject(
                URL,
                JsonNode.class
        );
    }
}