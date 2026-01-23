package cafe;

import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class DataManager {
    private static DataManager instance;
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<String> allOrders = new ArrayList<>();
     private int orderCount = 0;
    private final String EMP_FILE = "employees.txt";
    private final String ORDER_FILE = "orders.txt";

    private DataManager() {
        loadEmployees();
        loadOrders();
    }

    public static DataManager getInstance() {
        if (instance == null) instance = new DataManager();
        return instance;
    }

    // ---------------- Employees ----------------
    private void loadEmployees() {
        File f = new File(EMP_FILE);
        if (!f.exists()) {
            users.add(new User("admin", "admin123", "ADMIN"));
            return;
        }
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) {
                String[] parts = sc.nextLine().split(",");
                if (parts.length == 3) users.add(new User(parts[0], parts[1], parts[2]));
            }
        } catch (Exception e) { e.printStackTrace(); }
    }

   private void saveEmployees() {
    try (PrintWriter pw = new PrintWriter(new FileWriter(EMP_FILE))) {
        for (int i = 0; i < users.size(); i++) {
            User u = users.get(i);
            pw.println(u.username + "," + u.password + "," + u.role);
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}


   public User authenticate(String username, String password) {
    for (int i = 0; i < users.size(); i++) {
        User u = users.get(i);
        if (u.username.equals(username) && u.password.equals(password)) {
            return u;
        }
    }
    return null;
}


    public void addEmployee(String username, String password, String role) {
        users.add(new User(username, password, role));
        saveEmployees();
    }

    public void removeEmployee(String username) {
        users.removeIf(u -> u.username.equals(username));
        saveEmployees();
    }

public void updateEmployee(String username, String newPassword, String newRole) {
    for (int i = 0; i < users.size(); i++) {
        User u = users.get(i);
        if (u.username.equals(username)) {
            u.password = newPassword;
            u.role = newRole;
            saveEmployees();
            return;
        }
    }
    System.out.println("Employee not found!");
}

public void printAllEmployees() {
    System.out.println("\n===== EMPLOYEES LIST =====");
    for (int i = 0; i < users.size(); i++) {
        User u = users.get(i);
        System.out.println("Username: " + u.username + " | Role: " + u.role);
    }
}


    // ---------------- Orders ----------------
    private void loadOrders() {
        File f = new File(ORDER_FILE);
        if (!f.exists()) return;
        try (Scanner sc = new Scanner(f)) {
            while (sc.hasNextLine()) allOrders.add(sc.nextLine());
        } catch (Exception e) { e.printStackTrace(); }
    }

private void saveOrdersToFile() {
    try (PrintWriter pw = new PrintWriter(new FileWriter(ORDER_FILE))) {
        for (int i = 0; i < allOrders.size(); i++) {
            pw.println(allOrders.get(i));
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}

 public int getNextOrderNumber() {
        return orderCount + 1;
    }
    public void saveOrder(String username, Order order, double total) {
        StringBuilder details = new StringBuilder();
        details.append("Employee: ").append(username).append("|");
        details.append("OrderType: ").append(order.getOrderType()).append("|");
        for (int i = 0; i < order.getItems().size(); i++)
            details.append(order.getItems().get(i).name)
                    .append(" x ").append(order.getQuantities().get(i))
                    .append(" = ").append(order.getItems().get(i).price * order.getQuantities().get(i))
                    .append("|");
        details.append("Total=").append(total);
        allOrders.add(details.toString());
        saveOrdersToFile();
    }

public void printAllOrders() {
    if (allOrders.isEmpty()) { 
        System.out.println("No orders yet."); 
        return; 
    }

    System.out.println("\n===== ALL ORDERS =====");
    for (int i = 0; i < allOrders.size(); i++) {
        String order = allOrders.get(i);
        String[] parts = order.split("\\|");
        for (int j = 0; j < parts.length; j++) {
            System.out.println(parts[j]);
        }
        System.out.println("----------------------");
    }
}

public void generateSalesReport() {
    double totalSales = 0;
    for (int i = 0; i < allOrders.size(); i++) {
        String order = allOrders.get(i);
        String[] parts = order.split("\\|");
        for (int j = 0; j < parts.length; j++) {
            String p = parts[j];
            if (p.startsWith("Total=")) {
                totalSales += Double.parseDouble(p.split("=")[1]);
            }
        }
    }

    System.out.println("\n===================================");
    System.out.println("          -- Sales Report --        ");
    System.out.println("===================================");
    System.out.println("Total Orders: " + allOrders.size());
    System.out.println("Total Sales: Rs. " + totalSales);
}


    public ArrayList<User> getEmployees() { return users; }
}
