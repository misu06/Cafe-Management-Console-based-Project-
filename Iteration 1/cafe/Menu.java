package cafe;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class Menu {
    private ArrayList<MenuItem> items = new ArrayList<>();
    private final String MENU_FILE = "menu.txt";

    public Menu() {
        loadMenu();
        if (items.isEmpty()) {
            // default menu
            items.add(new MenuItem("Tea", 50));
            items.add(new MenuItem("Coffee", 120));
            items.add(new MenuItem("Sandwich", 200));
            items.add(new MenuItem("Burger", 350));
            saveMenu();
        }
    }

    void loadMenu() {
        File f = new File(MENU_FILE);
        if (!f.exists()) return;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    items.add(new MenuItem(parts[0], Double.parseDouble(parts[1])));
                }
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

 public void saveMenu() {
    try (PrintWriter pw = new PrintWriter(new FileWriter(MENU_FILE))) {
        for (int i = 0; i < items.size(); i++) {
            MenuItem item = items.get(i);
            pw.println(item.name + "," + item.price);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}


    public void displayMenu() {
    System.out.println("\n===================================");
    System.out.println("||           CAFE MENU              ||");
    System.out.println("===================================");

        for (int i = 0; i < items.size(); i++) {
            System.out.println((i + 1) + ". " + items.get(i).name + " - Rs. " + items.get(i).price);
        }
        
         System.out.println("===================================\n");
    }

    public MenuItem getItem(int index) {
        if (index >= 0 && index < items.size()) return items.get(index);
        return null;
    }

    public void addItem(String name, double price) {
        items.add(new MenuItem(name, price));
        saveMenu();
    }

    public void removeItem(int index) {
        if (index >= 0 && index < items.size()) {
            items.remove(index);
            saveMenu();
        } else {
            System.out.println("Invalid index!");
        }
    }

    public void updateItem(int index, String name, double price) {
        if (index >= 0 && index < items.size()) {
            items.get(index).name = name;
            items.get(index).price = price;
            saveMenu();
        } else System.out.println("Invalid index!");
    }

    public int size() { return items.size(); }
}
