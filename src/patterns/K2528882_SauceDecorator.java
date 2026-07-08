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

public class K2528882_SauceDecorator extends K2528882_IceCreamDecorator {
    private static final double SAUCE_COST = 60.0;
    private String sauceType;

    public K2528882_SauceDecorator(K2528882_IceCream iceCream, String sauceType) {
        super(iceCream);
        this.sauceType = sauceType;
    }

    @Override
    public String getDescription() {
        return wrappedIceCream.getDescription() + " + " + sauceType + " Sauce";
    }

    @Override
    public double getCost() {
        return wrappedIceCream.getCost() + SAUCE_COST;
    }
}
