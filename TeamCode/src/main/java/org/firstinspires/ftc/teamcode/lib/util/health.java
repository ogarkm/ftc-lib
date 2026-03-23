package org.firstinspires.ftc.teamcode.lib.util;

import java.util.ArrayList;
import java.util.List;

public class health {
    private static final List<String> faults = new ArrayList<>();

    public static void reportFault(String deviceName) {
        if (!faults.contains(deviceName)) {
            faults.add(deviceName);
        }
    }

    public static List<String> getFaults() {
        return faults;
    }

    public static void clear() {
        faults.clear();
    }
}