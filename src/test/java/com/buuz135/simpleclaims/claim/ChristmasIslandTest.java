package com.buuz135.simpleclaims.claim;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ChristmasIslandTest {
    @Test void onlyLivePortalWorlds() {
        String live = "instance-ChristmasIsland-ccfc4259-36dc-43f0-90cb-42eb7a86b74f";
        assertTrue(ChristmasIsland.matches(live));
        assertTrue(ChristmasIsland.matches(live.toLowerCase(java.util.Locale.ROOT)));
        for (String other : new String[]{null, "default", "christmas", "eldergrove", "eldergrove_christmas",
                "instance-ChristmasIsland-other", live + "-backup", "island-ccfc4259-36dc-43f0-90cb-42eb7a86b74f"}) {
            assertFalse(ChristmasIsland.matches(other));
        }
    }

    @Test void onlyPlayersCanMineReadyOre() {
        assertTrue(ChristmasIsland.canMine("ChristmasIsland_CaneOre", true, false));
        assertFalse(ChristmasIsland.canMine("ChristmasIsland_CaneOre", false, false));
        for (String block : new String[]{"ChristmasIsland_CaneOre_Broken", "ChristmasIsland_CaneTree",
                "ChristmasIsland_CaneGrove", "Soil_Snow", "Xmas_Gingerbread_Block", "ChristmasIsland_Return"}) {
            assertFalse(ChristmasIsland.canMine(block, true, false));
            assertFalse(ChristmasIsland.canMine(block, false, true));
            assertTrue(ChristmasIsland.canMine(block, true, true));
        }
    }

    @Test void gatheringAndTravelStayAvailable() {
        for (String id : new String[]{"ChristmasIsland_CaneTree", "ChristmasIsland_CaneGrove",
                "ChristmasIsland_CaneGrove_Wreath", "ChristmasIsland_CaneGrove_Snowfall",
                "ChristmasIsland_Return", "Xmas_Candy_Cane_Portal_Winterlight"}) {
            assertTrue(ChristmasIsland.canUse(id, "*" + id + "_Interactions_Use", false));
        }
        assertTrue(ChristmasIsland.canUse("Xmas_Santa_Sleigh", "Block_Seat", false));
        assertTrue(ChristmasIsland.canUse("Xmas_Gingerbread_Door", "Door", false));
        assertFalse(ChristmasIsland.canUse("ChristmasIsland_CaneTree_Picked", null, false));
        assertFalse(ChristmasIsland.canUse("Furniture_Christmas_Chest_Small", "Open_Container", false));
        assertTrue(ChristmasIsland.canUse("Furniture_Christmas_Chest_Small", "Open_Container", true));
    }
}
