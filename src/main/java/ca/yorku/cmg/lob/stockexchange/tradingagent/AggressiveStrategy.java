package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.orderbook.Ask;
import ca.yorku.cmg.lob.orderbook.Bid;
import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.BadNews;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.GoodNews;
import ca.yorku.cmg.lob.trader.Trader;
import ca.yorku.cmg.lob.tradestandards.IOrder;

/**
 * Aggressive trading strategy:
 * - reacts strongly to news
 * - buys/sells larger quantities and moves price more.
 */
public class AggressiveStrategy implements ITradingStrategy {

    private  Trader t;
    private  StockExchange exc;

  
    public AggressiveStrategy(Trader t, StockExchange exc) {
        this.t = t;
        this.exc = exc;
    }

    @Override
    public void actOnEvent(Event e, int pos, int price) {
        IOrder newOrder = null;

        if (e instanceof GoodNews) {
            // Aggressive buy: higher price, big quantity
            newOrder = new Bid(
                    t,
                    e.getSecrity(),
                    (int) Math.round(price * 1.05),
                    (int) Math.round(pos * 0.5),
                    e.getTime()
            );
        } else if (e instanceof BadNews) {
            // Aggressive sell: lower price, big quantity
            newOrder = new Ask(
                    t,
                    e.getSecrity(),
                    (int) Math.round(price * 0.90),
                    (int) Math.round(pos * 0.8),
                    e.getTime()
            );
        }

        if (newOrder != null) {
            exc.submitOrder(newOrder, e.getTime());
        }
    }
}