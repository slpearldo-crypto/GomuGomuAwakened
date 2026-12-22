package com.gomu.client;

public final class GearClient {
    private static boolean gearTwo = false;
    private GearClient() {}
    public static void toggle() { gearTwo = !gearTwo; }
    public static boolean isGearTwo() { return gearTwo; }
}
