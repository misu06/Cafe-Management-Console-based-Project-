/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cafe;

import java.util.ArrayList;
import java.util.Scanner;

public class LoginManager {

    private ArrayList<User> users;
    private Scanner sc = new Scanner(System.in);

    public LoginManager(ArrayList<User> users) {
        this.users = users;
    }

    public User login() {
System.out.println("\n===================================");
System.out.println("           CAFE LOGIN               ");
System.out.println("===================================");

System.out.print("  Username: ");
String u = sc.next();

System.out.print("  Password: ");
String p = sc.next();


        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).username.equals(u)
                && users.get(i).password.equals(p)) {
                return users.get(i);
            }
        }
        return null;
    }
}
