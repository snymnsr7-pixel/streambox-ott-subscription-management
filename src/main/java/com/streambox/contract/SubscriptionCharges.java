package com.streambox.contract;

import com.streambox.exception.InvalidSubscriptionException;

public interface SubscriptionCharges {

    double GST = 0.18;

    int MAX_MONTHS = 24;

    int MAX_DEVICES = 4;

    double PREPAY_DISCOUNT = 0.15;

    double calculateCost() throws InvalidSubscriptionException;
}
