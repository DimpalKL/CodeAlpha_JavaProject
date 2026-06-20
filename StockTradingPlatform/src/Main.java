import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ArrayList<Stock> market =
                new ArrayList<>();

        market.add(new Stock("TCS",3500));
        market.add(new Stock("INFY",1800));
        market.add(new Stock("WIPRO",500));

        Portfolio portfolio =
                new Portfolio();

        while(true) {

            System.out.println(
                    "\n===== STOCK TRADING PLATFORM =====");

            System.out.println("1. Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:

                    System.out.println(
                            "\nAvailable Stocks");

                    for(Stock s : market) {

                        System.out.println(
                                s.symbol +
                                        " : ₹" +
                                        s.price);
                    }

                    break;

                case 2:

                    System.out.print(
                            "Enter Stock Name: ");

                    String buyStock =
                            sc.next();

                    System.out.print(
                            "Quantity: ");

                    int buyQty =
                            sc.nextInt();

                    portfolio.buyStock(
                            buyStock,
                            buyQty);

                    break;

                case 3:

                    System.out.print(
                            "Enter Stock Name: ");

                    String sellStock =
                            sc.next();

                    System.out.print(
                            "Quantity: ");

                    int sellQty =
                            sc.nextInt();

                    portfolio.sellStock(
                            sellStock,
                            sellQty);

                    break;

                case 4:

                    portfolio.displayPortfolio();

                    break;

                case 5:

                    System.out.println(
                            "Thank You!");

                    System.exit(0);

                default:

                    System.out.println(
                            "Invalid Choice");
            }
        }
    }
}