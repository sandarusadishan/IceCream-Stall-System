/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_PaymentStrategy;

public class K2528882_CardPayment implements K2528882_PaymentStrategy {
    private String cardNumber;

    public K2528882_CardPayment(String cardNumber) {
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        String maskedCard = (cardNumber.length() > 4) ? cardNumber.substring(cardNumber.length() - 4) : cardNumber;
        System.out.println("Charging card ending **" + maskedCard + " for LKR " + amount);
        System.out.println("Payment Successful via Card.");
        return true;
    }

    @Override
    public String getMethodName() {
        return "Card Payment";
    }
}
