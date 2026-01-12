
package cafemanagment;

import java.util.ArrayList;

public class Menu {

    private ArrayList<MenuItem> items = new ArrayList<>();

    public Menu() {
        items.add(new MenuItem("Tea", 50));
        items.add(new MenuItem("Coffee", 120));
        items.add(new MenuItem("Sandwich", 200));
        items.add(new MenuItem("Burger", 350));
    }

    public void displayMenu() {
        System.out.println("\n----- Cafe Menu -----");
        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i).name + " - Rs. " + items.get(i).price);
        }
    }

    public MenuItem getItem(int choice) {
        if (choice > 0 && choice <= items.size()) {
            return items.get(choice - 1);
        }
        return null;
    }
}

