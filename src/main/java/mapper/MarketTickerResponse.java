package mapper;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class MarketTickerResponse {

    private String symbol;

    private Double lastPrice;

    private Double change24h;

    private Double volume24h;
}