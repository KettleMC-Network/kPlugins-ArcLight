package net.kettlemc.kcommon.java;

public class NumberUtil {
    public static boolean isInteger(String s) {
        if (s == null) return false;
        try { Integer.parseInt(s); return true; } catch (NumberFormatException e) { return false; }
    }
}
