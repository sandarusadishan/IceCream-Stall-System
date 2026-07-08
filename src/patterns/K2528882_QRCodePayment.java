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

public class K2528882_QRCodePayment implements K2528882_PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Scanning QR Code... Processing LKR " + amount + " via QR payment.");
        System.out.println("Payment Successful via QR Code.");
        return true;
    }

    @Override
    public String getMethodName() {
        return "QR Code Payment";
    }
}
