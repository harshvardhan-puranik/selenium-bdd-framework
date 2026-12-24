package com.training.utils;

import java.util.regex.Pattern;

public final class CheckoutDataGuardrail {
    private static final Pattern EMAIL_PATTERN = Pattern.compile("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}");
    private static final Pattern PHONE_PATTERN = Pattern.compile("(?:\\+?\\d{1,3}[\\s-]?)?(?:\\(?\\d{3}\\)?[\\s-]?)\\d{3}[\\s-]?\\d{4}");
    private static final Pattern CARD_PATTERN  = Pattern.compile("(?:\\d[ -]*?){13,16}");

    private CheckoutDataGuardrail() {}

    public static void validate(String firstName, String lastName, String postalCode) {
        String combined = String.join(" ", firstName, lastName, postalCode);
        if (EMAIL_PATTERN.matcher(combined).find()
                || PHONE_PATTERN.matcher(combined).find()
                || CARD_PATTERN.matcher(combined).find()) {
            throw new SecurityException("Blocked record containing email, phone, or card-like data: " + combined);
        }
    }
}
