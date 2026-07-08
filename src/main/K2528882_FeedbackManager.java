/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author SHAN
 */
import models.K2528882_Feedback;
import java.util.ArrayList;
import java.util.List;

public class K2528882_FeedbackManager {
    private List<K2528882_Feedback> feedbackList = new ArrayList<>();

    public void submitFeedback(String orderId, int rating, String comment) {
        K2528882_Feedback fb = new K2528882_Feedback(orderId, rating, comment);
        feedbackList.add(fb);
        System.out.println("Thank you! Feedback recorded: " + fb);
    }

    public double getAverageRating() {
        if (feedbackList.isEmpty()) return 0;
        int total = 0;
        for (K2528882_Feedback fb : feedbackList) {
            total += fb.getRating();
        }
        return (double) total / feedbackList.size();
    }

    public void printAllFeedback() {
        System.out.println("\n--- All Customer Feedback ---");
        for (K2528882_Feedback fb : feedbackList) {
            System.out.println(fb);
        }
        System.out.println("Average Rating: " + getAverageRating() + "/5");
    }
}