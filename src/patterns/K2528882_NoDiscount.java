/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
public class K2528882_NoDiscount implements K2528882_DiscountStrategy {
    @Override
    public double applyDiscount(double amount) {
        return amount;
    }
}
