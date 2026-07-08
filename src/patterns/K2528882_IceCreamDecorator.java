/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_IceCream;

public abstract class K2528882_IceCreamDecorator implements K2528882_IceCream {
    protected K2528882_IceCream wrappedIceCream;

    public K2528882_IceCreamDecorator(K2528882_IceCream iceCream) {
        this.wrappedIceCream = iceCream;
    }

    @Override
    public String getDescription() {
        return wrappedIceCream.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedIceCream.getCost();
    }
}
