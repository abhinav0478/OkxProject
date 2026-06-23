package controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
import mapper.MarketTickerResponse;
import service.MarketService;
import service.UserService;

@RestController
@RequestMapping("/api/market")
@RequiredArgsConstructor
public class MarketController {

    private final MarketService marketService;
    
    public MarketController(MarketService marketService) {
        this.marketService = marketService;
    }


    @GetMapping("/top20")
    public List<MarketTickerResponse> top20() {

        return marketService.getTop20Pairs();
    }
}