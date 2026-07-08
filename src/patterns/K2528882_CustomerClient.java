/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_Observer;

public class K2528882_CustomerClient implements K2528882_Observer {
    private String customerName;

    public K2528882_CustomerClient(String customerName) {
        this.customerName = customerName;
    }

    @Override
    public void update(String orderId, String status) {
        System.out.println("[Notification to " + customerName + "] Order " + orderId + " is now: " + status);
    }
}
