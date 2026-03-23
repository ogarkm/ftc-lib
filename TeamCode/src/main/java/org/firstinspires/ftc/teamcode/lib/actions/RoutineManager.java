package org.firstinspires.ftc.teamcode.lib.actions;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class RoutineManager {
    private final List<Action> activeRoutines = new ArrayList<>();

    public void run(Action action) {
        action.start();
        activeRoutines.add(action);
    }

    public void updateAll() {
        Iterator<Action> iterator = activeRoutines.iterator();
        while (iterator.hasNext()) {
            Action action = iterator.next();
            if (action.update()) {
                iterator.remove();
            }
        }
    }

    public void cancelAll() {
        activeRoutines.clear();
    }

    public boolean isBusy() {
        return !activeRoutines.isEmpty();
    }
}