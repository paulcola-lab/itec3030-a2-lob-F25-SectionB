package ca.yorku.cmg.lob.stockexchange.tradingagent;

import ca.yorku.cmg.lob.stockexchange.StockExchange;
import ca.yorku.cmg.lob.stockexchange.events.Event;
import ca.yorku.cmg.lob.stockexchange.events.NewsBoard;
import ca.yorku.cmg.lob.trader.Trader;

/**
 * A TradingAgent that reacts to events using a trading strategy.
 * NOW uses Strategy + Observer pattern.
 */
public class TradingAgent implements INewsObserver {

    protected Trader t;
    protected StockExchange exc;
    protected NewsBoard news;
	

    // STRATEGY
    protected ITradingStrategy strategy;

    /**
     * Constructor is called by Abstract Factory.
     */
    public TradingAgent(Trader t, StockExchange e, NewsBoard n, ITradingStrategy strategy) {
        this.t = t;
        this.exc = e;
        this.news = n;
        this.strategy = strategy;

        // OBSERVER: registers automatically
        n.registerObserver(this);
    }

    /**
     * OBSERVER callback (push model)
     */
    @Override
    public void update(Event e) {
        // Do we hold this stock?
        int position = exc.getAccounts()
                          .getTraderAccount(t)
                          .getPosition(e.getSecrity().getTicker());

        if (position > 0) {
            int price = exc.getPrice(e.getSecrity().getTicker());
            strategy.actOnEvent(e, position, price);
        }
    }

    /**
     * POLLING compatibility for pollingTest() – keeps old behaviour.
     */
    public void timeAdvancedTo(long time) {
        Event e = news.getEventAt(time);
		if (e != null) {
			int pos = exc.getAccounts()
						.getTraderAccount(t)
						.getPosition(e.getSecrity().getTicker());
			if (pos > 0) {
				int price = exc.getPrice(e.getSecrity().getTicker());
				strategy.actOnEvent(e, pos, price);
			}
		}
    }

    public Trader getTrader() {
        return t;
    }

	public StockExchange getExchange(){
		return exc;
	}
}