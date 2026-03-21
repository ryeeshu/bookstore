package edu.cmu.bookstore.validation;

import java.util.Set;

public class UsStates {

    private static final Set<String> VALID_STATES = Set.of(
            "AL", "AK", "AZ", "AR", "CA", "CO", "CT", "DE", "FL", "GA",
            "HI", "ID", "IL", "IN", "IA", "KS", "KY", "LA", "ME", "MD",
            "MA", "MI", "MN", "MS", "MO", "MT", "NE", "NV", "NH", "NJ",
            "NM", "NY", "NC", "ND", "OH", "OK", "OR", "PA", "RI", "SC",
            "SD", "TN", "TX", "UT", "VT", "VA", "WA", "WV", "WI", "WY",
            "DC"
    );

    private UsStates() {
    }

    public static boolean isValid(String state) {
        if (state == null) {
            return false;
        }
        return VALID_STATES.contains(state.trim().toUpperCase());
    }
}