package com.mrguasto.temporalpouch;

public class TemporalPouchInit {

    public static void init() {
        TemporalPouchMod.LOGGER.info("Temporal Pouch Inventory Slot mod initialized!");
    }

    public static boolean isTimeInABottle(String itemName) {
        if (itemName == null || itemName.isEmpty()) return false;
        String lowerName = itemName.toLowerCase();
        return lowerName.contains("time") && lowerName.contains("bottle");
    }
}
