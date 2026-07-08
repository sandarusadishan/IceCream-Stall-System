/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_IceCream;

public class K2528882_IceCreamOrder implements K2528882_IceCream {
    private String base;
    private double baseCost;
    private String flavor;
    private double flavorCost;
    private int quantity;

    public K2528882_IceCreamOrder(String base, double baseCost, String flavor, double flavorCost, int quantity) {
        this.base = base;
        this.baseCost = baseCost;
        this.flavor = flavor;
        this.flavorCost = flavorCost;
        this.quantity = quantity;
    }

    @Override
    public String getDescription() {
        return quantity + " x " + base + " with " + flavor + " flavor";
    }

    @Override
    public double getCost() {
        return (baseCost + flavorCost) * quantity;
    }
}


