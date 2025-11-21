package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public class TradingAgentConservative extends TradingAgent {

    public TradingAgentConservative(Trader t,
                                    StockExchange exc,
                                    NewsBoard news) {
       
        super(t, exc, news, new ConservativeStrategy(t, exc));
    }
}