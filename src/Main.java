import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StockPortfolio portfolio = new StockPortfolio();
        System.out.print("Enter number of stocks: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Enter details for Stock " + (i + 1));
            System.out.print("Stock Name: ");
            String name = sc.next();
            System.out.print("Number of Shares: ");
            int shares = sc.nextInt();
            System.out.print("Share Price: ");
            double price = sc.nextDouble();

            Stock stock = new Stock(name, shares, price);
            portfolio.addStock(stock);
        }

        portfolio.printStockReport();
    }
}
