import java.util.ArrayList;

public class StockPortfolio {
    ArrayList<Stock> stocks = new ArrayList<>();

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public void printStockReport() {
        double totalPortfolioValue = 0;
        System.out.println("Stock Report:");
        for (Stock stock : stocks) {
            double stockValue = stock.calculateStockValue();
            totalPortfolioValue += stockValue;
            System.out.println("Stock Name: " + stock.stockName);
            System.out.println("No of Shares: " + stock.numberOfShares);
            System.out.println("Share Price: " + stock.sharePrice);
            System.out.println("Stock Value: " + stockValue);
        }

        System.out.println("Total Stock Portfolio Value: " + totalPortfolioValue);
    }
}
