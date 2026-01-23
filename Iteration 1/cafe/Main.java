package cafe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DataManager dm = DataManager.getInstance();
        Menu menu = new Menu();

        while (true) {
System.out.println("\n****************************************************");
System.out.println("*                                                  *");
System.out.println("*             ** WELCOME TO CAFE TIMES **           *");
System.out.println("*                                                  *");
System.out.println("****************************************************");
System.out.println("*                                                  *");
System.out.println("*                   LOGIN PAGE                     *");
System.out.println("*                                                  *");
System.out.println("****************************************************");

System.out.print("\n>> Enter Username: ");
String username = sc.nextLine();

System.out.print(">> Enter Password: ");
String password = sc.nextLine();

System.out.println("\n****************************************************");
System.out.println("*                 Authenticating...               *");
System.out.println("****************************************************\n");


            User currentUser = dm.authenticate(username, password);
            if (currentUser == null) { System.out.println("Invalid credentials!"); continue; }

            if (currentUser.role.equals("ADMIN")) adminMenu(dm, menu, sc);
            else employeeMenu(dm, menu, currentUser, sc);
        }
    }

    private static void adminMenu(DataManager dm, Menu menu, Scanner sc) {
        boolean running = true;
        while (running) {
      
System.out.println("\n====================================================");
System.out.println("|                   ** ADMIN MENU **                 |");
System.out.println("====================================================");
System.out.println("| 1. Manage Employees                               |");
System.out.println("| 2. Inventory Management                           |");
System.out.println("| 3. View All Orders                                |");
System.out.println("| 4. Generate Sales Report                           |");
System.out.println("| 5. Back to Login                                   |");
System.out.println("----------------------------------------------------");
System.out.print(">> Select an option: ");
int choice = sc.nextInt();
sc.nextLine();

            switch (choice) {
                case 1:
                    boolean empMenu = true;
                    while (empMenu) {

System.out.println("\n====================================================");
System.out.println("|              ** EMPLOYEE MANAGEMENT **            |");
System.out.println("====================================================");
System.out.println("| 1. Add Employee                                  |");
System.out.println("| 2. Update Employee                               |");
System.out.println("| 3. Remove Employee                               |");
System.out.println("| 4. Print All Employees                            |");
System.out.println("| 5. Back                                          |");
System.out.println("----------------------------------------------------");
System.out.print(">> Select an option: ");
int empChoice = sc.nextInt();
sc.nextLine();


                     switch (empChoice) {
    case 1: {
        System.out.println("\n--- ADD EMPLOYEE ---");
        System.out.print("Enter Username: ");
        String u = sc.nextLine();
        System.out.print("Enter Password: ");
        String p = sc.nextLine();
        String r = "Employee"; // Role is defaulted to Employee
        dm.addEmployee(u, p, r);
        System.out.println("\nEmployee added successfully!");
        break;
    }
    case 2: {
        System.out.println("\n--- UPDATE EMPLOYEE ---");
        System.out.print("Enter Username to update: ");
        String uu = sc.nextLine();
        System.out.print("Enter New Password: ");
        String pp = sc.nextLine();
        String rr = "Employee"; // Role remains Employee
        dm.updateEmployee(uu, pp, rr);
        System.out.println("\nEmployee updated successfully!");
        break;
    }
    case 3: {
        System.out.println("\n--- REMOVE EMPLOYEE ---");
        System.out.print("Enter Username to remove: ");
        String rem = sc.nextLine();
        dm.removeEmployee(rem);
        System.out.println("\nEmployee removed successfully!");
        break;
    }
    case 4: {
        System.out.println("\n--- ALL EMPLOYEES ---");
        dm.printAllEmployees();
        break;
    }
    case 5: {
        System.out.println("\nReturning to Admin Menu...");
        empMenu = false;
        break;
    }
    default: {
        System.out.println("\nInvalid option! Please try again.");
        break;
    }
}

                    } break;

                case 2:
                    boolean invMenu = true;
                    while (invMenu) {
                
System.out.println("\n====================================================");
System.out.println("|               ** INVENTORY MANAGEMENT **          |");
System.out.println("====================================================");
System.out.println("| 1. Add Item                                      |");
System.out.println("| 2. Remove Item                                   |");
System.out.println("| 3. Update Item                                   |");
System.out.println("| 4. View Menu                                     |");
System.out.println("| 5. Back                                         |");
System.out.println("----------------------------------------------------");
System.out.print(">> Select an option: ");
int mChoice = sc.nextInt();
sc.nextLine();

    switch (mChoice) {
    case 1: {
        System.out.println("\n--- ADD ITEM ---");
        System.out.print("Enter Item Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Price: ");
        double price = sc.nextDouble(); 
        sc.nextLine(); // consume leftover newline
        menu.addItem(name, price);
        System.out.println("\nItem added successfully!");
        break;
    }
    case 2: {
        System.out.println("\n--- REMOVE ITEM ---");
        System.out.print("Enter Item Number to Remove: ");
        int idx = sc.nextInt() - 1; 
        sc.nextLine(); // consume leftover newline
        menu.removeItem(idx);
        System.out.println("\nItem removed successfully!");
        break;
    }
    case 3: {
        System.out.println("\n--- UPDATE ITEM ---");
        System.out.print("Enter Item Number to Update: ");
        int idxU = sc.nextInt() - 1; 
        sc.nextLine(); // consume leftover newline
        System.out.print("Enter New Name: ");
        String nameU = sc.nextLine();
        System.out.print("Enter New Price: ");
        double priceU = sc.nextDouble(); 
        sc.nextLine(); // consume leftover newline
        menu.updateItem(idxU, nameU, priceU);
        System.out.println("\nItem updated successfully!");
        break;
    }
    case 4: {
        System.out.println("\n--- CURRENT MENU ---");
        menu.displayMenu();
        break;
    }
    case 5: {
        System.out.println("\nReturning to Admin Menu...");
        invMenu = false;
        break;
    }
    default: {
        System.out.println("\nInvalid option! Please try again.");
        break;
    }
}

                    } break;

                case 3:
                {
                    dm.printAllOrders();
                }
                break;
                    
                case 4: dm.generateSalesReport(); break;
                case 5: running = false; break;
                default: System.out.println("Invalid!"); break;
            }
        }
    }

    private static void employeeMenu(DataManager dm, Menu menu, User user, Scanner sc) {
        boolean running = true;
        while (running) {
               
System.out.println("\n====================================================");
System.out.println("|                   ** Employee MENU **                 |");
System.out.println("====================================================");
System.out.println("| 1. Place Order                                   |");
System.out.println("| 2. View Menu                                     |"); 
System.out.println("| 3. Back to Login                                   |");
System.out.println("----------------------------------------------------");
System.out.print(">> Select an option: ");
            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1: OrderOperations.placeOrder(menu, dm, user); break;
                case 2: menu.displayMenu(); break;
                case 3: running = false; break;
                default: System.out.println("Invalid!"); break;
            }
        }
    }
}
