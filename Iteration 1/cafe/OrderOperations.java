package cafe;

import java.util.Scanner;

public class OrderOperations {
    public static void placeOrder(Menu menu, DataManager dm, User currentUser) {
        Scanner sc = new Scanner(System.in);

       System.out.println("\n===================================");
System.out.println("          CAFE ORDER TYPE           ");
System.out.println("===================================");
System.out.println("1. ️  Dine-In Order");
System.out.println("2.   Takeaway Order");
System.out.println("===================================");
System.out.print("Please select your order type (1 or 2): ");
int typeChoice = sc.nextInt();


        Order order = OrderFactory.createOrder(typeChoice);
        if (order == null) { System.out.println("Invalid order!"); return; }

        boolean orderRunning = true;
        while (orderRunning) {
           System.out.println("\n===================================");
System.out.println("           ORDER MENU               ");
System.out.println("===================================");
System.out.println("1.  Add Item");
System.out.println("2.️  Modify Item");
System.out.println("3.  Delete Item");
System.out.println("4.  Finish Order");
System.out.println("===================================");
System.out.print("Select an option (1-4): ");
int option = sc.nextInt();


            switch (option) {
                case 1: order.addItem(menu); break;
                case 2: order.modifyItem(menu); break;
                case 3: order.deleteItem(menu); break;
                case 4: orderRunning = false; break;
                default: System.out.println("Invalid option!"); break;
            }
        }

        double total = order.calculateBill();

        System.out.print("\nApply discount? (y/n): ");
        char applyDiscount = sc.next().charAt(0);
        BillingStrategy strategy;
        if (applyDiscount == 'y' || applyDiscount == 'Y') {
            System.out.print("Enter discount %: ");
            double percent = sc.nextDouble();
            strategy = new DiscountBilling(percent);
        } else strategy = new NormalBilling();

        double discountedTotal = strategy.getTotal(total);

       System.out.println("\n===== ORDER SUMMARY =====");
       System.out.println("Order No: " + dm.getNextOrderNumber());
System.out.println("Employee: " + currentUser.username);
System.out.println("Order Type: " + order.getOrderType());
System.out.println("-------------------------------");

for (int i = 0; i < order.getItems().size(); i++) {
    String itemName = order.getItems().get(i).name;
    int qty = order.getQuantities().get(i);
    double price = order.getItems().get(i).price;
    double itemTotal = price * qty;

    System.out.println(itemName + " x " + qty + " = Rs. " + itemTotal);
}

System.out.println("-------------------------------");
System.out.println("Original Total: Rs. " + total);
System.out.println("Total after discount: Rs. " + discountedTotal);
System.out.println("===============================\n");

        dm.saveOrder(currentUser.username, order, discountedTotal);
    }
}
