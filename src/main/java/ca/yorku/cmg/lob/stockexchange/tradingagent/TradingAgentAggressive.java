package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;


public class TradingAgentAggressive extends TradingAgent {

    public TradingAgentAggressive(Trader t,
                                  StockExchange exc,
                                  NewsBoard news) {
        
        super(t, exc, news, new AggressiveStrategy(t, exc));
    }
}