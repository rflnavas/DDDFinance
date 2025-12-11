package com.rnr.ddd.emoney;

/**
* A traversal utility class to handle common operations.
*/
public final class DataUtils {

    private DataUtils() {}

    public static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}
