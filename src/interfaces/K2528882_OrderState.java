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






