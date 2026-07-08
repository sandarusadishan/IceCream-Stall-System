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

public class K2528882_WalletPayment implements K2528882_PaymentStrategy {
    @Override
    public boolean pay(double amount) {
        System.out.println("Deducting LKR " + amount + " from Digital Wallet balance.");
        System.out.println("Payment Successful via Digital Wallet.");
        return true;
    }

    @Override
    public String getMethodName() {
        return "Digital Wallet Payment";
    }
}
