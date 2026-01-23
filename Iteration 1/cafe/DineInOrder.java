package cafe;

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
        MenuItem item = menu.getItem(choice - 1);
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
        System.out.println("\nNo items in the order to modify!");
        return;
    }

    // Display current order
    System.out.println("\n--- CURRENT ORDER ---");
    for (int i = 0; i < items.size(); i++) {
        System.out.println((i + 1) + ". " + items.get(i).name + " x " + quantities.get(i));
    }

    // Select item to modify
    System.out.print("\nSelect the item number to modify: ");
    int index = sc.nextInt() - 1;

    if (index < 0 || index >= items.size()) {
        System.out.println("\nInvalid selection!");
        return;
    }

    // Show menu for new item selection
    menu.displayMenu();
    System.out.print("\nSelect new item number: ");
    int newIndex = sc.nextInt() - 1;

    MenuItem newItem = menu.getItem(newIndex);
    if (newItem == null) {
        System.out.println("\nInvalid item selection!");
        return;
    }

    // Enter new quantity
    System.out.print("Enter new quantity: ");
    int newQty = sc.nextInt();

    // Update order
    items.set(index, newItem);
    quantities.set(index, newQty);

    System.out.println("\nItem updated successfully!");
}

@Override
public void deleteItem(Menu menu) {
    if (items.isEmpty()) {
        System.out.println("\nNo items in the order to delete!");
        return;
    }

    // Display current order
    System.out.println("\n--- CURRENT ORDER ---");
    for (int i = 0; i < items.size(); i++) {
        System.out.println((i + 1) + ". " + items.get(i).name + " x " + quantities.get(i));
    }

    // Select item to delete
    System.out.print("\nSelect the item number to delete: ");
    int index = sc.nextInt() - 1;

    if (index < 0 || index >= items.size()) {
        System.out.println("\nInvalid selection!");
        return;
    }

    // Remove item
    items.remove(index);
    quantities.remove(index);

    System.out.println("\nItem deleted successfully!");
}


    @Override
    public double calculateBill() {
        double total = 0;
        for (int i = 0; i < items.size(); i++)
            total += items.get(i).price * quantities.get(i);
        return total;
    }

    @Override
    public String getOrderType() { return "Dine-In"; }

    @Override
    public ArrayList<MenuItem> getItems() { return items; }

    @Override
    public ArrayList<Integer> getQuantities() { return quantities; }
}
