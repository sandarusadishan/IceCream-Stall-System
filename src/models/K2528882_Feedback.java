/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package models;

/**
 *
 * @author SHAN
 */
public class K2528882_Feedback {
    private String orderId;
    private int rating; // 1 to 5
    private String comment;

    public K2528882_Feedback(String orderId, int rating, String comment) {
        this.orderId = orderId;
        this.rating = rating;
        this.comment = comment;
    }

    public String getOrderId() { return orderId; }
    public int getRating() { return rating; }
    public String getComment() { return comment; }

    @Override
    public String toString() {
        return "Order [" + orderId + "] Rating: " + rating + "/5 - \"" + comment + "\"";
    }
}
