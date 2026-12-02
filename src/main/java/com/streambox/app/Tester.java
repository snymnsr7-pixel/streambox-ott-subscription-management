package com.streambox.app;

import com.streambox.exception.InvalidSubscriptionException;
import com.streambox.model.MobilePlan;
import com.streambox.model.PremiumPlan;
import com.streambox.model.StandardPlan;
import com.streambox.model.Subscription;

public class Tester {

    public Tester() {
    }

    public static void main(String[] args) {
        Subscription[] subscriptions = {
            new MobilePlan("Rhea Paul", 3, 1),
            new PremiumPlan("Kiran Bedi", 12, 4, 3),
            new StandardPlan("Dev Anand", 6, 5),
            new StandardPlan("Neha Joshi", 14, 3)
        };

        for (Subscription subscription : subscriptions) {
            try {
                subscription.displaySubscription();
            } catch (InvalidSubscriptionException e) {
                System.out.println("Error: " + e.getMessage());
            } finally {
                System.out.println("----------");
            }
        }

        try {
            System.out.println("Prepaid Cost (Subscription "
                    + subscriptions[0].getSubscriptionId() + "): "
                    + String.format("%.2f", subscriptions[0].calculateCost(true)));
        } catch (InvalidSubscriptionException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
