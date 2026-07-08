/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns;

/**
 *
 * @author SHAN
 */
import models.K2528882_IceCreamOrder;

public class K2528882_IceCreamBuilder {
    private String base;
    private double baseCost;
    private String flavor;
    private double flavorCost;
    private int quantity = 1;

    public K2528882_IceCreamBuilder chooseBase(String base, double cost) {
        this.base = base;
        this.baseCost = cost;
        return this;
    }

    public K2528882_IceCreamBuilder addFlavor(String flavor, double cost) {
        this.flavor = flavor;
        this.flavorCost = cost;
        return this;
    }

    public K2528882_IceCreamBuilder addQuantity(int qty) {
        this.quantity = qty;
        return this;
    }

    public K2528882_IceCreamOrder build() {
        return new K2528882_IceCreamOrder(base, baseCost, flavor, flavorCost, quantity);
    }
}


