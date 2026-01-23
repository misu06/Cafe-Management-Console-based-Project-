/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cafe;

public class User {
    public String username;
    public String password;
    public String role; // ADMIN or EMPLOYEE

    public User(String u, String p, String r) {
        username = u;
        password = p;
        role = r;
    }
}
