package net.kettlemc.kessentials.config;

import net.kettlemc.kcommon.java.FileUtil;
import net.kettlemc.kcommon.language.AdventureMessage;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

public final class Messages {

    private static final Path LANGUAGE_PATH = Paths.get("plugins", "kEssentials", "languages");
    private static final String DEFAULT_LANGUAGE_FILE = "de.json";

    public static AdventureMessage PREFIX;
    public static AdventureMessage NO_PERMISSION;
    public static AdventureMessage PLAYER_ONLY;
    public static AdventureMessage CONSOLE_ONLY;
    public static AdventureMessage PLAYER_NOT_FOUND;
    public static AdventureMessage COMMAND_DISABLED;
    public static AdventureMessage RESTART;
    public static AdventureMessage TIMEUNIT_SECOND;
    public static AdventureMessage TIMEUNIT_SECONDS;
    public static AdventureMessage TIMEUNIT_MINUTE;
    public static AdventureMessage TIMEUNIT_MINUTES;
    public static AdventureMessage TIMEUNIT_HOUR;
    public static AdventureMessage TIMEUNIT_HOURS;
    public static AdventureMessage JOIN_MESSAGE;
    public static AdventureMessage QUIT_MESSAGE;

    public static AdventureMessage TELEPORT_USAGE;
    public static AdventureMessage TELEPORTATION_SUCCESSFUL;
    public static AdventureMessage TELEPORTATION_CANCELLED;
    public static AdventureMessage TELEPORTATION_COOLDOWN;
    public static AdventureMessage TELEPORT_ALREADY_SCHEDULED;
    public static AdventureMessage TELEPORT_TELEPORTED;
    public static AdventureMessage TELEPORT_TELEPORTED_OTHER;

    public static AdventureMessage GAMEMODE_USAGE;
    public static AdventureMessage GAMEMODE_INVALID;
    public static AdventureMessage GAMEMODE_SET;
    public static AdventureMessage GAMEMODE_SET_OTHER;

    public static AdventureMessage FLY_USAGE;
    public static AdventureMessage FLY_ENABLED;
    public static AdventureMessage FLY_ENABLED_OTHER;
    public static AdventureMessage FLY_DISABLED;
    public static AdventureMessage FLY_DISABLED_OTHER;

    public static AdventureMessage SPEED_USAGE;
    public static AdventureMessage SPEED_INVALID;
    public static AdventureMessage SPEED_SET_WALKING;
    public static AdventureMessage SPEED_SET_FLYING;
    public static AdventureMessage SPEED_SET_WALKING_OTHER;
    public static AdventureMessage SPEED_SET_FLYING_OTHER;

    public static AdventureMessage FREEZE_USAGE;
    public static AdventureMessage FREEZE_FROZEN;
    public static AdventureMessage FREEZE_FROZEN_OTHER;
    public static AdventureMessage FREEZE_UNFROZEN;
    public static AdventureMessage FREEZE_UNFROZEN_OTHER;

    public static AdventureMessage VANISH_USAGE;
    public static AdventureMessage VANISH_VANISHED;
    public static AdventureMessage VANISH_VANISHED_OTHER;
    public static AdventureMessage VANISH_UNVANISHED;
    public static AdventureMessage VANISH_UNVANISHED_OTHER;

    public static AdventureMessage HEAL_USAGE;
    public static AdventureMessage HEAL_HEALED;
    public static AdventureMessage HEAL_HEALED_OTHER;

    public static AdventureMessage FEED_USAGE;
    public static AdventureMessage FEED_FED;
    public static AdventureMessage FEED_FED_OTHER;

    public static AdventureMessage REPAIR_USAGE;
    public static AdventureMessage REPAIR_REPAIRED;
    public static AdventureMessage REPAIR_REPAIRED_OTHER;
    public static AdventureMessage REPAIR_NO_ITEM;
    public static AdventureMessage REPAIR_NO_ITEM_OTHER;
    public static AdventureMessage REPAIR_NOT_REPAIRABLE;
    public static AdventureMessage REPAIR_NOT_REPAIRABLE_OTHER;

    public static AdventureMessage MATERIAL;
    public static AdventureMessage MATERIAL_INFO;

    public static AdventureMessage SUICIDE;

    public static AdventureMessage HOME_USAGE;
    public static AdventureMessage HOME_SET_USAGE;
    public static AdventureMessage HOME_DELETE_USAGE;
    public static AdventureMessage HOME_LIST_HEADER;
    public static AdventureMessage HOME_LIST_ENTRY;
    public static AdventureMessage HOME_LIST_HOVER;
    public static AdventureMessage HOME_ALREADY_EXISTS;
    public static AdventureMessage HOME_DOES_NOT_EXIST;
    public static AdventureMessage HOME_INVALID_NAME;
    public static AdventureMessage HOME_MAX_HOMES_REACHED;
    public static AdventureMessage HOME_SET;
    public static AdventureMessage HOME_DELETED;
    public static AdventureMessage HOME_NOT_FOUND;

    public static AdventureMessage WARP_USAGE;
    public static AdventureMessage WARP_SET_USAGE;
    public static AdventureMessage WARP_DELETE_USAGE;
    public static AdventureMessage WARP_LIST_HEADER;
    public static AdventureMessage WARP_LIST_ENTRY;
    public static AdventureMessage WARP_LIST_HOVER;
    public static AdventureMessage WARP_ALREADY_EXISTS;
    public static AdventureMessage WARP_DOES_NOT_EXIST;
    public static AdventureMessage WARP_INVALID_NAME;
    public static AdventureMessage WARP_SET;
    public static AdventureMessage WARP_DELETED;
    public static AdventureMessage WARP_NOT_FOUND;

    public static AdventureMessage ENDERCHEST_USAGE;
    public static AdventureMessage ENDERCHEST_OPENED;

    public static AdventureMessage INVENTORY_USAGE;
    public static AdventureMessage INVENTORY_UNAVAILABLE;
    public static AdventureMessage ARMOR_USAGE;

    public static AdventureMessage ENCHANTINGTABLE_USAGE;
    public static AdventureMessage WORKBENCH_USAGE;
    public static AdventureMessage WORKBENCH_OPENED;
    public static AdventureMessage ANVIL_USAGE;
    public static AdventureMessage ANVIL_OPENED;
    public static AdventureMessage ANVIL_OPENED_OTHER;
    public static AdventureMessage ANVIL_UNAVAILABLE;

    public static AdventureMessage CHATCLEAR_CLEARED;
    public static AdventureMessage RELOAD_SUCCESS;
    public static AdventureMessage RELOAD_FAIL;

    public static AdventureMessage TIME_USAGE;
    public static AdventureMessage MORNING;
    public static AdventureMessage DAY;
    public static AdventureMessage MIDDAY;
    public static AdventureMessage EVENING;
    public static AdventureMessage NIGHT;

    public static AdventureMessage DISCORD_WELCOME_MESSAGE;
    public static AdventureMessage DISCORD_CHAT_FORMAT;
    public static AdventureMessage DISCORD_CHAT_FORMAT_MINECRAFT;
    public static AdventureMessage DISCORD_CLEARLAGG;
    public static AdventureMessage DISCORD_ONLINE_LIST;
    public static AdventureMessage DISCORD_NO_PLAYERS;
    public static AdventureMessage DISCORD_NO_PERMISSION;
    public static AdventureMessage DISCORD_STARTUP;
    public static AdventureMessage DISCORD_SHUTDOWN;
    public static AdventureMessage DISCORD_RESTART;
    public static AdventureMessage DISCORD_RESTART_INSTANT;
    public static AdventureMessage DISCORD_RESTART_MINECRAFT;
    public static AdventureMessage DISCORD_RESTART_MESSAGE;
    public static AdventureMessage DISCORD_JOIN;
    public static AdventureMessage DISCORD_QUIT;

    public static AdventureMessage TPA_REQUEST_USAGE;
    public static AdventureMessage TPA_TPACCEPT_USAGE;
    public static AdventureMessage TPA_TPDENY_USAGE;
    public static AdventureMessage TPA_OTHER_ONLY;
    public static AdventureMessage TPA_REQUEST_SENT;
    public static AdventureMessage TPA_REQUEST_RECEIVED;
    public static AdventureMessage TPA_REQUEST_ACCEPT;
    public static AdventureMessage TPA_REQUEST_DENY;
    public static AdventureMessage TPA_REQUEST_ACCEPT_HOVER;
    public static AdventureMessage TPA_REQUEST_DENY_HOVER;
    public static AdventureMessage TPA_REQUEST_ALREADY_SENT;
    public static AdventureMessage TPA_REQUEST_ACCEPTED;
    public static AdventureMessage TPA_REQUEST_DENIED;
    public static AdventureMessage TPA_TPACCEPT;
    public static AdventureMessage TPA_TPDENY;
    public static AdventureMessage TPA_LIST;
    public static AdventureMessage TPA_LIST_NO_REQUEST;
    public static AdventureMessage TPA_LIST_ENTRY;

    private Messages() {
    }

    public static void load() {
        loadInternal();
    }

    public static boolean reload() {
        loadInternal();
        return true;
    }

    private static void loadInternal() {
        try {
            saveDefaultLanguageFiles();
            Map<String, String> defaults = readLanguage(DEFAULT_LANGUAGE_FILE);
            Map<String, String> selected = readLanguage(resolveLanguageFile());
            Map<String, String> values = new HashMap<>(defaults);
            values.putAll(selected);
            assign(values);
        } catch (IOException e) {
            e.printStackTrace();
            assign(new HashMap<>());
        }
    }

    private static void assign(Map<String, String> values) {
        PREFIX = adventure(values, "messages.common.prefix");
        NO_PERMISSION = adventure(values, "messages.common.no-permission");
        PLAYER_ONLY = adventure(values, "messages.common.player-only");
        CONSOLE_ONLY = adventure(values, "messages.common.console-only");
        PLAYER_NOT_FOUND = adventure(values, "messages.common.player-not-found");
        COMMAND_DISABLED = adventure(values, "messages.common.command-disabled");
        RESTART = adventure(values, "messages.common.restart");
        TIMEUNIT_SECOND = adventure(values, "messages.common.timeunit.second");
        TIMEUNIT_SECONDS = adventure(values, "messages.common.timeunit.seconds");
        TIMEUNIT_MINUTE = adventure(values, "messages.common.timeunit.minute");
        TIMEUNIT_MINUTES = adventure(values, "messages.common.timeunit.minutes");
        TIMEUNIT_HOUR = adventure(values, "messages.common.timeunit.hour");
        TIMEUNIT_HOURS = adventure(values, "messages.common.timeunit.hours");
        JOIN_MESSAGE = adventure(values, "messages.common.join");
        QUIT_MESSAGE = adventure(values, "messages.common.quit");

        TELEPORT_USAGE = adventure(values, "messages.teleport.usage");
        TELEPORTATION_SUCCESSFUL = adventure(values, "messages.teleport.teleportation-successful");
        TELEPORTATION_CANCELLED = adventure(values, "messages.teleport.teleportation-cancelled");
        TELEPORTATION_COOLDOWN = adventure(values, "messages.teleport.teleportation-cooldown");
        TELEPORT_ALREADY_SCHEDULED = adventure(values, "messages.teleport.already-scheduled");
        TELEPORT_TELEPORTED = adventure(values, "messages.teleport.teleported");
        TELEPORT_TELEPORTED_OTHER = adventure(values, "messages.teleport.teleported-other");

        GAMEMODE_USAGE = adventure(values, "messages.gamemode.usage");
        GAMEMODE_INVALID = adventure(values, "messages.gamemode.invalid");
        GAMEMODE_SET = adventure(values, "messages.gamemode.set");
        GAMEMODE_SET_OTHER = adventure(values, "messages.gamemode.set-other");

        FLY_USAGE = adventure(values, "messages.fly.usage");
        FLY_ENABLED = adventure(values, "messages.fly.enabled");
        FLY_ENABLED_OTHER = adventure(values, "messages.fly.enabled-other");
        FLY_DISABLED = adventure(values, "messages.fly.disabled");
        FLY_DISABLED_OTHER = adventure(values, "messages.fly.disabled-other");

        SPEED_USAGE = adventure(values, "messages.speed.usage");
        SPEED_INVALID = adventure(values, "messages.speed.invalid");
        SPEED_SET_WALKING = adventure(values, "messages.speed.set.walking");
        SPEED_SET_FLYING = adventure(values, "messages.speed.set.flying");
        SPEED_SET_WALKING_OTHER = adventure(values, "messages.speed.set-other.walking");
        SPEED_SET_FLYING_OTHER = adventure(values, "messages.speed.set-other.flying");

        FREEZE_USAGE = adventure(values, "messages.freeze.usage");
        FREEZE_FROZEN = adventure(values, "messages.freeze.frozen");
        FREEZE_FROZEN_OTHER = adventure(values, "messages.freeze.frozen-other");
        FREEZE_UNFROZEN = adventure(values, "messages.freeze.unfrozen");
        FREEZE_UNFROZEN_OTHER = adventure(values, "messages.freeze.unfrozen-other");

        VANISH_USAGE = adventure(values, "messages.vanish.usage");
        VANISH_VANISHED = adventure(values, "messages.vanish.vanished");
        VANISH_VANISHED_OTHER = adventure(values, "messages.vanish.vanished-other");
        VANISH_UNVANISHED = adventure(values, "messages.vanish.unvanished");
        VANISH_UNVANISHED_OTHER = adventure(values, "messages.vanish.unvanished-other");

        HEAL_USAGE = adventure(values, "messages.heal.usage");
        HEAL_HEALED = adventure(values, "messages.heal.healed");
        HEAL_HEALED_OTHER = adventure(values, "messages.heal.healed-other");

        FEED_USAGE = adventure(values, "messages.feed.usage");
        FEED_FED = adventure(values, "messages.feed.fed");
        FEED_FED_OTHER = adventure(values, "messages.feed.fed-other");

        REPAIR_USAGE = adventure(values, "messages.repair.usage");
        REPAIR_REPAIRED = adventure(values, "messages.repair.repaired");
        REPAIR_REPAIRED_OTHER = adventure(values, "messages.repair.repaired-other");
        REPAIR_NO_ITEM = adventure(values, "messages.repair.no-item");
        REPAIR_NO_ITEM_OTHER = adventure(values, "messages.repair.no-item-other");
        REPAIR_NOT_REPAIRABLE = adventure(values, "messages.repair.not-repairable");
        REPAIR_NOT_REPAIRABLE_OTHER = adventure(values, "messages.repair.not-repairable-other");

        MATERIAL = adventure(values, "messages.material", "<gray><material>:<damage></gray>");
        MATERIAL_INFO = adventure(values, "messages.material-info", "<gray>Material: <material> Damage: <damage></gray>");

        SUICIDE = adventure(values, "messages.suicide.killed");

        HOME_USAGE = adventure(values, "messages.home.usage");
        HOME_SET_USAGE = adventure(values, "messages.home.set.usage");
        HOME_DELETE_USAGE = adventure(values, "messages.home.delete.usage");
        HOME_LIST_HEADER = adventure(values, "messages.home.list.header");
        HOME_LIST_ENTRY = adventure(values, "messages.home.list.entry");
        HOME_LIST_HOVER = adventure(values, "messages.home.list.hover");
        HOME_ALREADY_EXISTS = adventure(values, "messages.home.set.already-exists");
        HOME_DOES_NOT_EXIST = adventure(values, "messages.home.delete.doesnt-exist");
        HOME_INVALID_NAME = adventure(values, "messages.home.set.invalid-name");
        HOME_MAX_HOMES_REACHED = adventure(values, "messages.home.set.max");
        HOME_SET = adventure(values, "messages.home.set.set");
        HOME_DELETED = adventure(values, "messages.home.delete.deleted");
        HOME_NOT_FOUND = adventure(values, "messages.home.not-found");

        WARP_USAGE = adventure(values, "messages.warp.usage");
        WARP_SET_USAGE = adventure(values, "messages.warp.set.usage");
        WARP_DELETE_USAGE = adventure(values, "messages.warp.delete.usage");
        WARP_LIST_HEADER = adventure(values, "messages.warp.list.header");
        WARP_LIST_ENTRY = adventure(values, "messages.warp.list.entry");
        WARP_LIST_HOVER = adventure(values, "messages.warp.list.hover");
        WARP_ALREADY_EXISTS = adventure(values, "messages.warp.set.already-exists");
        WARP_DOES_NOT_EXIST = adventure(values, "messages.warp.delete.doesnt-exist");
        WARP_INVALID_NAME = adventure(values, "messages.warp.set.invalid-name");
        WARP_SET = adventure(values, "messages.warp.set.set");
        WARP_DELETED = adventure(values, "messages.warp.delete.deleted");
        WARP_NOT_FOUND = adventure(values, "messages.warp.not-found");

        ENDERCHEST_USAGE = adventure(values, "messages.enderchest.usage", "<gray>/enderchest [<player>]</gray>");
        ENDERCHEST_OPENED = adventure(values, "messages.enderchest.opened", "<green>Opened ender chest.</green>");

        INVENTORY_USAGE = adventure(values, "messages.inventory.usage", "<gray>/inventorysee <player></gray>");
        INVENTORY_UNAVAILABLE = adventure(values, "messages.inventory.unavailable", "<red>Unable to open inventory.</red>");
        ARMOR_USAGE = adventure(values, "messages.armor.usage", "<gray>/armorsee <player></gray>");

        ENCHANTINGTABLE_USAGE = adventure(values, "messages.gui.enchantingtable.usage", "<gray>/enchantingtable</gray>");
        WORKBENCH_USAGE = adventure(values, "messages.workbench.usage", "<gray>/workbench</gray>");
        WORKBENCH_OPENED = adventure(values, "messages.workbench.opened", "<green>Opened workbench.</green>");
        ANVIL_USAGE = adventure(values, "messages.anvil.usage", "<gray>/anvil [player]</gray>");
        ANVIL_OPENED = adventure(values, "messages.anvil.opened", "<green>Opened anvil.</green>");
        ANVIL_OPENED_OTHER = adventure(values, "messages.anvil.opened-other", "<green>Opened anvil for <target>.</green>");
        ANVIL_UNAVAILABLE = adventure(values, "messages.anvil.unavailable", "<red>Unable to open anvil.</red>");

        CHATCLEAR_CLEARED = adventure(values, "messages.chat.cleared");
        RELOAD_SUCCESS = adventure(values, "messages.reload.success");
        RELOAD_FAIL = adventure(values, "messages.reload.fail");

        TIME_USAGE = adventure(values, "messages.time.usage");
        MORNING = adventure(values, "messages.time.morning");
        DAY = adventure(values, "messages.time.day");
        MIDDAY = adventure(values, "messages.time.midday");
        EVENING = adventure(values, "messages.time.evening");
        NIGHT = adventure(values, "messages.time.night");

        DISCORD_WELCOME_MESSAGE = adventure(values, "messages.discord.minecraft.welcome");
        DISCORD_CHAT_FORMAT = adventure(values, "messages.discord.chat-format");
        DISCORD_CHAT_FORMAT_MINECRAFT = adventure(values, "messages.discord.minecraft.chat-format");
        DISCORD_CLEARLAGG = adventure(values, "messages.discord.clearlagg");
        DISCORD_ONLINE_LIST = adventure(values, "messages.discord.online.list");
        DISCORD_NO_PLAYERS = adventure(values, "messages.discord.online.no-players");
        DISCORD_NO_PERMISSION = adventure(values, "messages.discord.no-permission");
        DISCORD_STARTUP = adventure(values, "messages.discord.startup");
        DISCORD_SHUTDOWN = adventure(values, "messages.discord.shutdown");
        DISCORD_RESTART = adventure(values, "messages.discord.restart.countdown");
        DISCORD_RESTART_INSTANT = adventure(values, "messages.discord.restart.instant");
        DISCORD_RESTART_MINECRAFT = adventure(values, "messages.discord.minecraft.restart.countdown");
        DISCORD_RESTART_MESSAGE = adventure(values, "messages.discord.restart.countdown");
        DISCORD_JOIN = adventure(values, "messages.discord.join");
        DISCORD_QUIT = adventure(values, "messages.discord.quit");

        TPA_REQUEST_USAGE = adventure(values, "messages.tpa.tpa.usage");
        TPA_TPACCEPT_USAGE = adventure(values, "messages.tpa.tpaccept.usage");
        TPA_TPDENY_USAGE = adventure(values, "messages.tpa.tpdeny.usage");
        TPA_OTHER_ONLY = adventure(values, "messages.tpa.tpa.other-only");
        TPA_REQUEST_SENT = adventure(values, "messages.tpa.tpa.sent");
        TPA_REQUEST_RECEIVED = adventure(values, "messages.tpa.tpa.received");
        TPA_REQUEST_ACCEPT = adventure(values, "messages.tpa.tpa.accept");
        TPA_REQUEST_DENY = adventure(values, "messages.tpa.tpa.deny");
        TPA_REQUEST_ACCEPT_HOVER = adventure(values, "messages.tpa.tpa.accept-hover");
        TPA_REQUEST_DENY_HOVER = adventure(values, "messages.tpa.tpa.deny-hover");
        TPA_REQUEST_ALREADY_SENT = adventure(values, "messages.tpa.tpa.already-sent");
        TPA_REQUEST_ACCEPTED = adventure(values, "messages.tpa.tpa.accepted");
        TPA_REQUEST_DENIED = adventure(values, "messages.tpa.tpa.denied");
        TPA_TPACCEPT = adventure(values, "messages.tpa.tpaccept.tpaccept");
        TPA_TPDENY = adventure(values, "messages.tpa.tpdeny.tpdeny");
        TPA_LIST = adventure(values, "messages.tpa.list.header");
        TPA_LIST_NO_REQUEST = adventure(values, "messages.tpa.list.no-request");
        TPA_LIST_ENTRY = adventure(values, "messages.tpa.list.entry");
    }

    private static AdventureMessage adventure(Map<String, String> values, String key) {
        return adventure(values, key, key);
    }

    private static AdventureMessage adventure(Map<String, String> values, String key, String fallback) {
        String value = values.get(key);
        if (value == null) {
            value = fallback;
        }
        return AdventureMessage.of(value);
    }

    private static void saveDefaultLanguageFiles() throws IOException {
        FileUtil.saveResourceAsFile(Messages.class, "lang/en.json", LANGUAGE_PATH.resolve("en.json"));
        FileUtil.saveResourceAsFile(Messages.class, "lang/de.json", LANGUAGE_PATH.resolve("de.json"));
    }

    private static Path resolveLanguageFile() {
        Locale locale = Locale.forLanguageTag(Configuration.DEFAULT_LANGUAGE.getValue());
        if (locale == null) {
            return LANGUAGE_PATH.resolve(DEFAULT_LANGUAGE_FILE);
        }
        String tag = locale.toLanguageTag();
        Path exact = LANGUAGE_PATH.resolve(tag + ".json");
        if (Files.exists(exact)) {
            return exact;
        }
        if (tag.contains("-")) {
            String base = tag.substring(0, tag.indexOf('-'));
            Path basePath = LANGUAGE_PATH.resolve(base + ".json");
            if (Files.exists(basePath)) {
                return basePath;
            }
        }
        Path languageOnly = LANGUAGE_PATH.resolve(locale.getLanguage() + ".json");
        if (Files.exists(languageOnly)) {
            return languageOnly;
        }
        return LANGUAGE_PATH.resolve(DEFAULT_LANGUAGE_FILE);
    }

    private static Map<String, String> readLanguage(String fileName) throws IOException {
        return readLanguage(LANGUAGE_PATH.resolve(fileName));
    }

    private static Map<String, String> readLanguage(Path file) throws IOException {
        if (file == null || !Files.exists(file)) {
            return Map.of();
        }
        String content = Files.readString(file, StandardCharsets.UTF_8);
        Object root = new SimpleJsonParser(content).parse();
        Map<String, String> map = new HashMap<>();
        flatten(root, "", map);
        return map;
    }

    @SuppressWarnings("unchecked")
    private static void flatten(Object value, String prefix, Map<String, String> target) {
        if (value instanceof Map<?, ?> map) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                Object keyObj = entry.getKey();
                if (!(keyObj instanceof String)) {
                    continue;
                }
                String key = (String) keyObj;
                String fullKey = prefix.isEmpty() ? key : prefix + "." + key;
                flatten(entry.getValue(), fullKey, target);
            }
        } else if (value instanceof String) {
            target.put(prefix, (String) value);
        }
    }

    private static final class SimpleJsonParser {
        private final String text;
        private int index;

        private SimpleJsonParser(String text) {
            this.text = Objects.requireNonNull(text, "text");
        }

        Object parse() {
            skipWhitespace();
            Object value = parseValue();
            skipWhitespace();
            return value;
        }

        private Object parseValue() {
            skipWhitespace();
            if (index >= text.length()) {
                return Map.of();
            }
            char c = text.charAt(index);
            if (c == '{') {
                return parseObject();
            }
            if (c == '"') {
                return parseString();
            }
            throw new IllegalStateException("Unexpected character '" + c + "' at position " + index);
        }

        private Map<String, Object> parseObject() {
            Map<String, Object> map = new HashMap<>();
            expect('{');
            skipWhitespace();
            if (peek('}')) {
                index++;
                return map;
            }
            while (index < text.length()) {
                skipWhitespace();
                String key = parseString();
                skipWhitespace();
                expect(':');
                skipWhitespace();
                Object value = parseValue();
                map.put(key, value);
                skipWhitespace();
                if (peek(',')) {
                    index++;
                    continue;
                }
                if (peek('}')) {
                    index++;
                    break;
                }
                throw new IllegalStateException("Expected ',' or '}' at position " + index);
            }
            return map;
        }

        private String parseString() {
            expect('"');
            StringBuilder builder = new StringBuilder();
            while (index < text.length()) {
                char c = text.charAt(index++);
                if (c == '"') {
                    break;
                }
                if (c == '\\') {
                    if (index >= text.length()) {
                        break;
                    }
                    char escaped = text.charAt(index++);
                    switch (escaped) {
                        case '"':
                        case '\\':
                        case '/':
                            builder.append(escaped);
                            break;
                        case 'b':
                            builder.append('\b');
                            break;
                        case 'f':
                            builder.append('\f');
                            break;
                        case 'n':
                            builder.append('\n');
                            break;
                        case 'r':
                            builder.append('\r');
                            break;
                        case 't':
                            builder.append('\t');
                            break;
                        case 'u':
                            if (index + 4 <= text.length()) {
                                String hex = text.substring(index, index + 4);
                                builder.append((char) Integer.parseInt(hex, 16));
                                index += 4;
                            }
                            break;
                        default:
                            builder.append(escaped);
                    }
                } else {
                    builder.append(c);
                }
            }
            return builder.toString();
        }

        private void expect(char expected) {
            if (index >= text.length() || text.charAt(index) != expected) {
                throw new IllegalStateException("Expected '" + expected + "' at position " + index);
            }
            index++;
        }

        private boolean peek(char expected) {
            return index < text.length() && text.charAt(index) == expected;
        }

        private void skipWhitespace() {
            while (index < text.length()) {
                char c = text.charAt(index);
                if (c == ' ' || c == '\n' || c == '\r' || c == '\t') {
                    index++;
                } else {
                    break;
                }
            }
        }
    }
}
