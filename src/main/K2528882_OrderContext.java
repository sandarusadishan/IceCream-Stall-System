/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_OrderState;
import patterns.K2528882_OrderNotifier;
import patterns.K2528882_PlacedState;

public class K2528882_OrderContext {
    private K2528882_OrderState currentState;
    private String orderId;
    private K2528882_OrderNotifier notifier;

    public K2528882_OrderContext(String orderId, K2528882_OrderNotifier notifier) {
        this.orderId = orderId;
        this.notifier = notifier;
        this.currentState = new K2528882_PlacedState(); // initial state
        notifier.notifyAllObservers(orderId, currentState.getStatusName());
    }

    public void setState(K2528882_OrderState state) {
        this.currentState = state;
        notifier.notifyAllObservers(orderId, state.getStatusName());
    }

    public void moveToNextStage() {
        currentState.next(this);
    }

    public String getCurrentStatus() {
        return currentState.getStatusName();
    }
}