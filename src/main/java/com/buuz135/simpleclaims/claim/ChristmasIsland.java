package com.buuz135.simpleclaims.claim;

import java.util.regex.Pattern;

/** Only portal instances. The builder world and seasonal spawn copies retain their own rules. */
public final class ChristmasIsland {
    private static final Pattern INSTANCE = Pattern.compile(
            "instance-ChristmasIsland-[0-9a-f]{8}-(?:[0-9a-f]{4}-){3}[0-9a-f]{12}", Pattern.CASE_INSENSITIVE);

    private ChristmasIsland() {}

    public static boolean matches(String world) {
        return world != null && world.regionMatches(true, 0, "instance-ChristmasIsland-", 0, "instance-ChristmasIsland-".length())
                && INSTANCE.matcher(world).matches();
    }

    public static boolean canMine(String id, boolean player, boolean bypass) {
        return player && (bypass || "ChristmasIsland_CaneOre".equals(id));
    }

    public static boolean canUse(String id, String root, boolean bypass) {
        if (bypass || "Door".equals(root) || "Block_Seat".equals(root)) return true;
        return switch (id) {
            case "ChristmasIsland_CaneTree", "ChristmasIsland_CaneGrove",
                 "ChristmasIsland_CaneGrove_Snowfall", "ChristmasIsland_CaneGrove_Wreath",
                 "ChristmasIsland_Return", "Xmas_Candy_Cane_Portal_Winterlight" -> true;
            default -> false;
        };
    }
}
