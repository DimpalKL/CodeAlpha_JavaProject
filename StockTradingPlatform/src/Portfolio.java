import java.util.HashMap;

public class Portfolio {

    HashMap<String,Integer> holdings =
            new HashMap<>();

    public void buyStock(String stock,
                         int quantity) {

        holdings.put(stock,
                holdings.getOrDefault(stock,0)
                        + quantity);

        System.out.println("Stock Purchased!");
    }

    public void sellStock(String stock,
                          int quantity) {

        if(holdings.containsKey(stock)) {

            int currentQty =
                    holdings.get(stock);

            if(currentQty >= quantity) {

                holdings.put(stock,
                        currentQty - quantity);

                System.out.println("Stock Sold!");
            }
            else {
                System.out.println(
                        "Not enough shares.");
            }
        }
        else {
            System.out.println(
                    "Stock not found.");
        }
    }

    public void displayPortfolio() {

        System.out.println("\nPortfolio");

        for(String stock :
                holdings.keySet()) {

            System.out.println(
                    stock + " : "
                            + holdings.get(stock)
                            + " shares");
        }
    }
}