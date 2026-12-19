package com.vikky.shortener.service;

/**
 * Turns a number into a short string using 62 characters: 0-9, a-z, A-Z.
 *
 *   0 -> "0",   9 -> "9",   10 -> "a",   61 -> "Z",   62 -> "10"
 *
 * It works like converting a number to binary or hex, just in base 62.
 */
public final class Base62 {

    public static final String ALPHABET =
            "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    private Base62() {
    }

    /**
     * STEP 1 (yours): convert a non-negative number to base 62.
     *
     * Hint: repeatedly take  number % 62  (that's the next digit, from the right),
     * then  number = number / 62 , until the number is 0.
     * Build the digits with a StringBuilder and reverse it at the end.
     * Don't forget the special case: 0 -> "0".
     *
     * Run Base62Test to check your work.
     */
    public static String encode(long number) {
        throw new UnsupportedOperationException("TODO step 1: implement Base62.encode");
    }
}
