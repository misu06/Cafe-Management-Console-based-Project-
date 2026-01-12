package cafemanagment;
import java.util.ArrayList;



public interface Order {
    void addItem(Menu menu);
    void modifyItem(Menu menu);
    double calculateBill();
    String getOrderType();
    ArrayList<MenuItem> getItems();
    ArrayList<Integer> getQuantities();
}
