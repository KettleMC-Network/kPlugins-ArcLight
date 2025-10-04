package org.bukkit;

public enum ChatColor {
    BLACK('0'),
    DARK_BLUE('1'),
    DARK_GREEN('2'),
    DARK_AQUA('3'),
    DARK_RED('4'),
    DARK_PURPLE('5'),
    GOLD('6'),
    GRAY('7'),
    DARK_GRAY('8'),
    BLUE('9'),
    GREEN('a'),
    AQUA('b'),
    RED('c'),
    LIGHT_PURPLE('d'),
    YELLOW('e'),
    WHITE('f'),
    MAGIC('k'),
    BOLD('l'),
    STRIKETHROUGH('m'),
    UNDERLINE('n'),
    ITALIC('o'),
    RESET('r');

    private final char code;

    ChatColor(char code) {
        this.code = code;
    }

    public char getChar() {
        return code;
    }

    public static String stripColor(String input) {
        if (input == null) {
            return null;
        }
        StringBuilder builder = new StringBuilder();
        boolean skip = false;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (skip) {
                skip = false;
                continue;
            }
            if (c == '\u00A7' && i + 1 < input.length()) {
                skip = true;
                continue;
            }
            builder.append(c);
        }
        return builder.toString();
    }

    public static String translateAlternateColorCodes(char altColorChar, String textToTranslate) {
        if (textToTranslate == null) {
            return null;
        }
        char[] b = textToTranslate.toCharArray();
        for (int i = 0; i < b.length - 1; i++) {
            if (b[i] == altColorChar && isColorCode(b[i + 1])) {
                b[i] = '\u00A7';
                b[i + 1] = Character.toLowerCase(b[i + 1]);
            }
        }
        return new String(b);
    }

    private static boolean isColorCode(char c) {
        c = Character.toLowerCase(c);
        for (ChatColor color : values()) {
            if (color.code == c) {
                return true;
            }
        }
        return false;
    }
}
