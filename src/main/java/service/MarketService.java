package service;

import java.util.List;

import mapper.MarketTickerResponse;

public interface MarketService {

    List<MarketTickerResponse> getTop20Pairs();
}