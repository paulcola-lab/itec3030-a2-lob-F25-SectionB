package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

public abstract class AbstractTradingAgentFactory {

    /**
     * Factory method for creating a TradingAgent with a specific
     * trader type and trading style.
     *
     * @param type  "Institutional" or "Retail"
     * @param style "Conservative" or "Aggressive"
     * @param t     underlying Trader
     * @param exc   StockExchange
     * @param news  NewsBoard
     * @return a configured TradingAgent
     */
    public static TradingAgent create(
            String type,
            String style,
            Trader t,
            StockExchange exc,
            NewsBoard news) {

        // 1) pick the trading strategy
        ITradingStrategy strategy;
        if (style.equalsIgnoreCase("Conservative")) {
            strategy = new ConservativeStrategy(t, exc);   
        } else {
            strategy = new AggressiveStrategy(t, exc);     
        }

        // 2) pick the concrete TradingAgent type
        if (type.equalsIgnoreCase("Institutional")) {
            return new TradingAgentInstitutional(t, exc, news, strategy);
        } else {
            // default to Retail if not "Institutional"
            return new TradingAgentRetail(t, exc, news, strategy);
        }
    }
}