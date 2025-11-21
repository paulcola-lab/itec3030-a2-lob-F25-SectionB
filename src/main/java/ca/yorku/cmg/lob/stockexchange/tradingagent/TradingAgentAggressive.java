package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * Legacy helper class: an aggressive trading agent.
 * Now just wraps TradingAgent with AggressiveStrategy.
 */
public class TradingAgentAggressive extends TradingAgent {

    public TradingAgentAggressive(Trader t,
                                  StockExchange exc,
                                  NewsBoard news) {
        // ✅ use the NEW 4-argument constructor
        super(t, exc, news, new AggressiveStrategy(t, exc));
    }
}