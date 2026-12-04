package io.github.rushiranpise.gameunlocker;

import android.os.Build;
import java.lang.reflect.Field;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class GAMEUNLOCKER implements IXposedHookLoadPackage {
    private static final String FREE_FIRE = "com.dts.freefireth";
    private static final String FREE_FIRE_MAX = "com.dts.freefiremax";

    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam param) {
        if (param == null || !(FREE_FIRE.equals(param.packageName)
                || FREE_FIRE_MAX.equals(param.packageName))) return;
        boolean manufacturer = setProperty("MANUFACTURER", "Xiaomi");
        boolean model = setProperty("MODEL", "23049PCD8G");
        XposedBridge.log("Game Unlocker V15: " + param.packageName
                + (manufacturer && model ? " profile applied" : " profile incomplete"));
    }

    private static boolean setProperty(String key, String value) {
        try {
            Field field = Build.class.getDeclaredField(key);
            field.setAccessible(true);
            try {
                field.set(null, value);
                return value.equals(field.get(null));
            } finally {
                field.setAccessible(false);
            }
        } catch (ReflectiveOperationException | RuntimeException e) {
            XposedBridge.log("Game Unlocker V15: " + key + " unavailable: "
                    + e.getClass().getSimpleName());
            return false;
        }
    }
}
