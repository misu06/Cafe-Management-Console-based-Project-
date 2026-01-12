package cafemanagment;

import java.util.ArrayList;

public class DataManager {

    private static DataManager instance;
    private ArrayList<String> allOrders;
    private int orderCount = 0;

    private DataManager() {
        allOrders = new ArrayList<>();
        System.out.println("DataManager initialized");
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    public void saveOrder(String orderDetails) {
        orderCount++;
        allOrders.add("Order No: " + orderCount + "\n" + orderDetails);
        System.out.println("\n--- Order Saved Successfully ---");
    }

    public void printAllOrders() {
        if (allOrders.isEmpty()) {
            System.out.println("\nNo orders placed yet.");
            return;
        }

       System.out.println("\n===== ALL ORDERS DETAILS =====");

for (int i = 0; i < allOrders.size(); i++) {
    System.out.println(allOrders.get(i));
    System.out.println("----------------------------");
}

    }
}


