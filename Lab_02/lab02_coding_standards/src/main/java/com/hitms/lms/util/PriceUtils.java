package com.hitms.lms.util;

import java.util.Locale;

/**
 * Small helpers for working with prices (Tasks 2 and 3: Javadoc and Checkstyle).
 */
public final class PriceUtils {

    /** Sample tax rate used in the demo: 17 percent written as a fraction. */
    public static final double SAMPLE_TAX_RATE = 0.17;

    private PriceUtils() {
        // Utility class: not meant to be instantiated.
    }

    /**
     * Reduces a price by a percentage discount.
     *
     * @param price the original price, zero or more
     * @param discountPercent the discount as a percentage between 0 and 100
     * @return the price after the discount has been applied
     * @throws IllegalArgumentException if the price or discount is out of range
     */
    public static double applyDiscount(double price, double discountPercent) {
        if (price < 0 || discountPercent < 0 || discountPercent > 100) {
            throw new IllegalArgumentException("Price or discount is out of range");
        }
        // Turn the percentage into a fraction first, then subtract it from the price.
        return price - price * discountPercent / 100;
    }

    /**
     * Adds tax to a price.
     *
     * @param price the price before tax
     * @param taxRate the tax rate as a fraction, for example 0.17 for 17 percent
     * @return the price including tax
     */
    public static double addTax(double price, double taxRate) {
        return price + price * taxRate;
    }

    /**
     * Formats a price for display with two decimal places.
     *
     * @param price the amount to format
     * @return the text, for example "Rs. 1053.00"
     */
    public static String formatPrice(double price) {
        return String.format(Locale.ROOT, "Rs. %.2f", price);
    }
}
