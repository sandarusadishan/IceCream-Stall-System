/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package interfaces;

/**
 *
 * @author SHAN
 */
import main.K2528882_OrderContext;

public interface K2528882_OrderState {
    void next(K2528882_OrderContext context);
    String getStatusName();
}
// Placed State implementation
public class K2528882_PlacedState implements K2528882_OrderState {
    @Override
    public void next(K2528882_OrderContext context) {
        context.setState(new K2528882_PreparingState());
    }
    @Override
    public String getStatusName() { return "Order Placed"; }
}







