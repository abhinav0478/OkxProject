package service;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;

import client.OkxClient;
import lombok.RequiredArgsConstructor;
import mapper.MarketTickerResponse;

@Service
@RequiredArgsConstructor
public class MarketServiceImpl implements MarketService {

    private final OkxClient okxClient;
    
    public MarketServiceImpl(OkxClient okxClient) {
        this.okxClient = okxClient;
    }

    private final Map<String, MarketTickerResponse> cache =
            new ConcurrentHashMap<>();

    @Override
    public List<MarketTickerResponse> getTop20Pairs() {

        return cache.values()
                .stream()
                .sorted(
                        Comparator.comparing(
                                MarketTickerResponse::getVolume24h
                        ).reversed()
                )
                .limit(20)
                .toList();
    }

    public void refreshMarketData() {

        JsonNode root = okxClient.fetchTickers();

        JsonNode data = root.get("data");

        cache.clear();

        for (JsonNode node : data) {

            MarketTickerResponse ticker =
                    MarketTickerResponse.builder()
                            .symbol(node.get("instId").asText())
                            .lastPrice(
                                    node.get("last").asDouble()
                            )
                            .change24h(
                                    node.get("sodUtc0").asDouble()
                            )
                            .volume24h(
                                    node.get("vol24h").asDouble()
                            )
                            .build();

            cache.put(
                    ticker.getSymbol(),
                    ticker
            );
        }
    }
}