package cafe;

import java.util.ArrayList;

public interface Order {
    void addItem(Menu menu);
    void modifyItem(Menu menu);
    void deleteItem(Menu menu);
    double calculateBill();
    String getOrderType();
    ArrayList<MenuItem> getItems();
    ArrayList<Integer> getQuantities();
}
