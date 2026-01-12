package cafemanagment;


import java.util.ArrayList;
import java.util.Scanner;

public class DineInOrder implements Order {

    private ArrayList<MenuItem> items = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void addItem(Menu menu) {
        menu.displayMenu();
        System.out.print("Select item number: ");
        int choice = sc.nextInt();

        MenuItem item = menu.getItem(choice);
        if (item == null) {
            System.out.println("Invalid item!");
            return;
        }

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        items.add(item);
        quantities.add(qty);
    }

    @Override
    public void modifyItem(Menu menu) {
        if (items.isEmpty()) {
            System.out.println("No items to modify!");
            return;
        }

        System.out.println("\nCurrent Order:");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i).name + " x " + quantities.get(i));
        }

        System.out.print("Select item number to modify: ");
        int index = sc.nextInt() - 1;

        if (index < 0 || index >= items.size()) {
            System.out.println("Invalid selection!");
            return;
        }

        menu.displayMenu();
        System.out.print("Select new item number: ");
        int newChoice = sc.nextInt();

        MenuItem newItem = menu.getItem(newChoice);
        if (newItem == null) {
            System.out.println("Invalid item!");
            return;
        }

        System.out.print("Enter new quantity: ");
        int newQty = sc.nextInt();

        items.set(index, newItem);
        quantities.set(index, newQty);
    }

    @Override
    public double calculateBill() {
        double total = 0;
        for (int i = 0; i < items.size(); i++) {
            total += items.get(i).price * quantities.get(i);
        }
        return total;
    }

    @Override
    public String getOrderType() {
        return "Dine-In";
    }

    @Override
    public ArrayList<MenuItem> getItems() {
        return items;
    }

    @Override
    public ArrayList<Integer> getQuantities() {
        return quantities;
    }
}



