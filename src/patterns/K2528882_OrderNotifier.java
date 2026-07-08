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
import java.util.ArrayList;
import java.util.List;

public class K2528882_OrderNotifier {
    private List<K2528882_Observer> observers = new ArrayList<>();

    public void addObserver(K2528882_Observer observer) {
        observers.add(observer);
    }

    public void removeObserver(K2528882_Observer observer) {
        observers.remove(observer);
    }

    public void notifyAllObservers(String orderId, String status) {
        for (K2528882_Observer obs : observers) {
            obs.update(orderId, status);
        }
    }
}
