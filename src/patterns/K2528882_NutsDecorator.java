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

public class K2528882_NutsDecorator extends K2528882_IceCreamDecorator {
    private static final double NUTS_COST = 80.0;

    public K2528882_NutsDecorator(K2528882_IceCream iceCream) {
        super(iceCream);
    }

    @Override
    public String getDescription() {
        return wrappedIceCream.getDescription() + " + Crushed Nuts";
    }

    @Override
    public double getCost() {
        return wrappedIceCream.getCost() + NUTS_COST;
    }
}
