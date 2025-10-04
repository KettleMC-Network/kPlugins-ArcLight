package net.kettlemc.kcommon.java;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class StringUtil {
    public static <T> List<String> copyPartialMatches(String token, Iterable<T> originals, Function<T,String> mapper) {
        java.util.List<String> base = new java.util.ArrayList<>();
        for (T t : originals) base.add(mapper.apply(t));
        return org.bukkit.util.StringUtil.copyPartialMatches(token == null ? "" : token, base, new java.util.ArrayList<>());
    }
    public static java.util.List<String> copyPartialMatches(String token, Iterable<String> originals, java.util.List<String> output) {
        java.util.List<String> base = new java.util.ArrayList<>();
        for (String s : originals) base.add(s);
        return org.bukkit.util.StringUtil.copyPartialMatches(token == null ? "" : token, base, output);
    }
    public static String stripEmojis(String s) {
        if (s == null) return "";
        return s.replaceAll("[\uD800-\uDBFF][\uDC00-\uDFFF]", "");
    }
}
