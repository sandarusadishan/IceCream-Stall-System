/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_OrderState;
import main.K2528882_OrderContext;

public class K2528882_ReadyState implements K2528882_OrderState {
    @Override
    public void next(K2528882_OrderContext context) {
        context.setState(new K2528882_DeliveredState());
    }

    @Override
    public String getStatusName() {
        return "Ready for Pickup";
    }
}
