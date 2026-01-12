package cafemanagment;

public class OrderFactory {

    public static Order createOrder(int choice) {

        if(choice == 1){
            return new DineInOrder();
        } 
        else if (choice == 2) {
            return new TakeawayOrder();
        } 
        else {
            return null;
        }
    }
}


