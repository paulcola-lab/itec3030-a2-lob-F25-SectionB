package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * Legacy helper class: a conservative trading agent.
 * Now just wraps TradingAgent with ConservativeStrategy.
 */
public class TradingAgentConservative extends TradingAgent {

    public TradingAgentConservative(Trader t,
                                    StockExchange exc,
                                    NewsBoard news) {
        // ✅ use the NEW 4-argument constructor
        super(t, exc, news, new ConservativeStrategy(t, exc));
    }
}