/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cafe;

public class DiscountBilling implements BillingStrategy {
    private double percent;

    public DiscountBilling(double p) {
        percent = p;
    }

    public double getTotal(double amount) {
        return amount - (amount * percent / 100);
    }
}
