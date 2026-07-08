/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package main;

/**
 *
 * @author SHAN
 */
import interfaces.K2528882_IceCream;
import interfaces.K2528882_PaymentStrategy;
import patterns.*;
import models.K2528882_IceCreamOrder;
import java.util.Scanner;

public class K2528882_Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("====== WELCOME TO CUSTOM ICE CREAM STALL ======");

        
        K2528882_IceCreamBuilder builder = new K2528882_IceCreamBuilder();

        System.out.println("\nStep 1: Choose Your Base");
        System.out.println("1. Waffle Cone (LKR 250.0)");
        System.out.println("2. Cup (LKR 200.0)");
        System.out.print("Enter choice (1/2): ");
        int baseChoice = scanner.nextInt();
        String base = (baseChoice == 1) ? "Waffle Cone" : "Cup";
        double baseCost = (baseChoice == 1) ? 250.0 : 200.0;

        System.out.println("\nStep 2: Choose Your Flavor");
        System.out.println("1. Madagascar Vanilla (LKR 150.0)");
        System.out.println("2. Belgian Chocolate (LKR 180.0)");
        System.out.println("3. Strawberry Swirl (LKR 160.0)");
        System.out.print("Enter choice (1/2/3): ");
        int flavorChoice = scanner.nextInt();
        String flavor;
        double flavorCost;
        switch (flavorChoice) {
            case 2 -> {
                flavor = "Belgian Chocolate";
                flavorCost = 180.0;
            }
            case 3 -> {
                flavor = "Strawberry Swirl";
                flavorCost = 160.0;
            }
            default -> {
                flavor = "Madagascar Vanilla";
                flavorCost = 150.0;
            }
        }

        System.out.print("\nEnter quantity: ");
        int quantity = scanner.nextInt();

        K2528882_IceCreamOrder basicIceCream = builder.chooseBase(base, baseCost)
                .addFlavor(flavor, flavorCost)
                .addQuantity(quantity)
                .build();

        // 2. Adding Extra Toppings (Decorator Pattern)
        K2528882_IceCream fullyLoadedIceCream = basicIceCream;

        System.out.print("\nAdd Sprinkles? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            fullyLoadedIceCream = new K2528882_SprinklesDecorator(fullyLoadedIceCream);
        }

        System.out.print("Add Crushed Nuts? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            fullyLoadedIceCream = new K2528882_NutsDecorator(fullyLoadedIceCream);
        }

        System.out.print("Add Sauce? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            System.out.print("Enter sauce type (e.g. Chocolate/Caramel): ");
            String sauceType = scanner.next();
            fullyLoadedIceCream = new K2528882_SauceDecorator(fullyLoadedIceCream, sauceType);
        }

        System.out.print("Add Whipped Cream? (y/n): ");
        if (scanner.next().equalsIgnoreCase("y")) {
            fullyLoadedIceCream = new K2528882_WhippedCreamDecorator(fullyLoadedIceCream);
        }

        System.out.println("\nYour Order Summary:");
        System.out.println(fullyLoadedIceCream.getDescription());
        System.out.println("Subtotal: LKR " + fullyLoadedIceCream.getCost());

        // 2b. Apply promotional discount (Strategy)
        System.out.print("\nApply promotional discount? (y/n): ");
        K2528882_DiscountStrategy discount;
        if (scanner.next().equalsIgnoreCase("y")) {
            System.out.print("Enter discount percentage: ");
            double percent = scanner.nextDouble();
            discount = new K2528882_PercentageDiscount(percent);
        } else {
            discount = new K2528882_NoDiscount();
        }
        double finalAmount = discount.applyDiscount(fullyLoadedIceCream.getCost());
        System.out.println("Total Amount Due: LKR " + finalAmount);

        // 3. Real-Time Order Tracking (Observer Pattern) + State Pattern
        System.out.print("\nEnter your name: ");
        String customerName = scanner.next();

        System.out.println("\nStep 3: Placing Order...");
        K2528882_OrderNotifier notifier = new K2528882_OrderNotifier();
        K2528882_CustomerClient customer = new K2528882_CustomerClient(customerName);
        notifier.addObserver(customer);

        System.out.print("Enter Order ID: ");
        String orderId = scanner.next();

        K2528882_OrderContext orderContext = new K2528882_OrderContext(orderId, notifier);
        orderContext.moveToNextStage(); // Placed -> Preparing
        orderContext.moveToNextStage(); // Preparing -> Ready
        orderContext.moveToNextStage(); // Ready -> Delivered

        // 4. Simulated Payment Handling (Strategy Pattern)
        System.out.println("\nStep 4: Proceeding to Checkout...");
        System.out.println("Choose Payment Method: 1. QR Code  2. Card  3. Digital Wallet");
        System.out.print("Enter choice (1/2/3): ");
        int payChoice = scanner.nextInt();

        K2528882_PaymentStrategy paymentMethod;
        if (payChoice == 2) {
            System.out.print("Enter card number: ");
            String cardNumber = scanner.next();
            paymentMethod = new K2528882_CardPayment(cardNumber);
        } else if (payChoice == 3) {
            paymentMethod = new K2528882_WalletPayment();
        } else {
            paymentMethod = new K2528882_QRCodePayment();
        }
        paymentMethod.pay(finalAmount);

        // Print formatted receipt/bill
        System.out.println("\n========================================");
        System.out.println("        CUSTOM ICE CREAM STALL");
        System.out.println("========================================");
        System.out.println("Order ID   : " + orderId);
        System.out.println("Customer   : " + customerName);
        System.out.println("----------------------------------------");
        System.out.println("Item       : " + fullyLoadedIceCream.getDescription());
        System.out.println("Subtotal   : LKR " + fullyLoadedIceCream.getCost());
        System.out.println("Discount   : Applied");
        System.out.println("Total Paid : LKR " + finalAmount);
        System.out.println("Payment    : " + paymentMethod.getMethodName());
        System.out.println("Status     : " + orderContext.getCurrentStatus());
        System.out.println("========================================");
        System.out.println("       THANK YOU, VISIT AGAIN!");
        System.out.println("========================================");

        // 5. Feedback and Ratings
        System.out.println("\nStep 5: Customer Feedback...");
        System.out.print("Rate your order (1-5): ");
        int rating = scanner.nextInt();
        scanner.nextLine(); // consume leftover newline
        System.out.print("Leave a comment: ");
        String comment = scanner.nextLine();

        K2528882_FeedbackManager feedbackManager = new K2528882_FeedbackManager();
        feedbackManager.submitFeedback(orderId, rating, comment);
        feedbackManager.printAllFeedback();

        System.out.println("\n====== ORDER COMPLETE - THANK YOU! ======");
        scanner.close();
    }
}
