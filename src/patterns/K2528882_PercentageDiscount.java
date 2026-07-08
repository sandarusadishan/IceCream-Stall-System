/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
public class K2528882_PercentageDiscount implements K2528882_DiscountStrategy {
    private double percentage;

    public K2528882_PercentageDiscount(double percentage) {
        this.percentage = percentage;
    }

    @Override
    public double applyDiscount(double amount) {
        double discounted = amount - (amount * percentage / 100);
        System.out.println("Applied " + percentage + "% promotional discount.");
        return discounted;
    }
}
