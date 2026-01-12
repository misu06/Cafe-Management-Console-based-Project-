package cafemanagment;


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        DataManager dm = DataManager.getInstance();

        boolean systemRunning = true;

        System.out.println("===== Cafe Times Management System =====");

        while (systemRunning) {

            System.out.println("\n1. Dine-In Order");
            System.out.println("2. Takeaway Order");
            System.out.print("Select Order Type: ");

            int typeChoice = sc.nextInt();
            Order order = OrderFactory.createOrder(typeChoice);

            if (order == null) {
                System.out.println("Invalid order type!");
                continue;
            }

            boolean orderRunning = true;

            while (orderRunning) {
                System.out.println("\n--- Order Menu ---");
                System.out.println("1. Add Item");
                System.out.println("2. Modify Item");
                System.out.println("3. Finish Order");
                System.out.print("Choose option: ");

                int option = sc.nextInt();

                switch (option) {
                    case 1:
                        order.addItem(menu);
                        break;
                    case 2:
                        order.modifyItem(menu);
                        break;
                    case 3:
                        orderRunning = false;
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            }

         System.out.println("\n===== ORDER SUMMARY =====");
System.out.println("Order Type: " + order.getOrderType());

String details = "Order Type: " + order.getOrderType() + "\n";

for (int i = 0; i < order.getItems().size(); i++) {

    String name = order.getItems().get(i).name;
    int qty = order.getQuantities().get(i);
    double price = order.getItems().get(i).price;

    double itemTotal = price * qty;

    System.out.println(name + " x " + qty + " = Rs. " + itemTotal);
    details += name + " x " + qty + " = Rs. " + itemTotal + "\n";
}

double total = order.calculateBill();

System.out.println("Total Bill: Rs. " + total);
details += "Total Bill: Rs. " + total;

           
            dm.saveOrder(details.toString());

            
            System.out.println("\nWhat do you want to do next?");
            System.out.println("1. Add New Order");
            System.out.println("2. Print All Orders Details");
            System.out.println("3. Exit");
            System.out.print("Select option: ");

            int choice = sc.nextInt();

            if (choice == 2) {
                dm.printAllOrders();
            } else if (choice == 3) {
                systemRunning = false;
            }
        }

        System.out.println("\nSystem closed. Thank you for using Cafe Time’s!");
        sc.close();
    }
}
