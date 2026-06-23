package service;

import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
@EnableScheduling
public class MarketDataScheduler {

    private final MarketServiceImpl service;

    public MarketDataScheduler(MarketServiceImpl service) {
        this.service = service;
    }

    @Scheduled(fixedRate = 5000)
    public void refresh() {
        service.refreshMarketData();
    }
}