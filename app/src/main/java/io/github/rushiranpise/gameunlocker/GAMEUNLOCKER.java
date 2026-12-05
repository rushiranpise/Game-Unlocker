package io.github.rushiranpise.gameunlocker;

import android.os.Build;
import java.lang.reflect.Field;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;

public final class GAMEUNLOCKER implements IXposedHookLoadPackage {
    @Override
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam param) {
        if (param == null || param.packageName == null) return;
        boolean applied;
        // Only packages with an original, explicit game profile are supported.
        switch (param.packageName) {
            case "com.dts.freefiremax":
            case "com.dts.freefireth":
            case "com.mobile.legends":
                applied = applyProfile("MANUFACTURER", "Xiaomi", "MODEL", "23049PCD8G");
                break;
            case "com.activision.callofduty.shooter":
            case "com.activision.callofudty.warzone":
            case "com.ea.gp.fifamobile":
            case "com.gameloft.android.ANMP.GloftA9HM":
            case "com.madfingergames.legends":
            case "com.pearlabyss.blackdesertm":
            case "com.pearlabyss.blackdesertm.gl":
                applied = applyProfile("BRAND", "asus", "MANUFACTURER", "asus", "DEVICE", "AI2201", "MODEL", "ASUS_AI2201");
                break;
            case "com.garena.game.codm":
            case "com.tencent.tmgp.kr.codm":
            case "com.vng.codmvn":
            case "com.garena.game.kgvn":
                applied = applyProfile("MANUFACTURER", "Sony", "MODEL", "SO-52A");
                break;
            case "com.netease.lztgglobal":
            case "com.pubg.imobile":
            case "com.pubg.krmobile":
            case "com.rekoo.pubgm":
            case "com.riotgames.league.wildrift":
            case "com.riotgames.league.wildrifttw":
            case "com.riotgames.league.wildriftvn":
            case "com.riotgames.league.teamfighttactics":
            case "com.riotgames.league.teamfighttacticstw":
            case "com.riotgames.league.teamfighttacticsvn":
            case "com.tencent.ig":
            case "com.tencent.tmgp.pubgmhd":
            case "com.vng.pubgmobile":
            case "vng.games.revelation.mobile":
            case "com.ngame.allstar.eu":
            case "com.mojang.minecraftpe":
            case "com.YoStar.AetherGazer":
            case "com.miHoYo.GenshinImpact":
            case "com.garena.game.lmjx":
                applied = applyProfile("MANUFACTURER", "OnePlus", "MODEL", "IN2020");
                break;
            case "com.epicgames.fortnite":
            case "com.epicgames.portal":
            case "com.tencent.lolm":
            case "jp.konami.pesam":
                applied = applyProfile("MANUFACTURER", "OnePlus", "MODEL", "LE2123");
                break;
            case "com.ea.gp.apexlegendsmobilefps":
            case "com.mobilelegends.mi":
            case "com.levelinfinite.hotta.gp":
            case "com.supercell.clashofclans":
            case "com.vng.mlbbvn":
                applied = applyProfile("MANUFACTURER", "Xiaomi", "MODEL", "2107113SI");
                break;
            case "com.levelinfinite.sgameGlobal":
            case "com.tencent.tmgp.sgame":
                applied = applyProfile("MANUFACTURER", "Xiaomi", "MODEL", "2210132C");
                break;
            case "com.proximabeta.mf.uamo":
                applied = applyProfile("MANUFACTURER", "blackshark", "MODEL", "2SM-X706B");
                break;
            case "com.tencent.KiHan":
            case "com.tencent.tmgp.cf":
            case "com.tencent.tmgp.cod":
            case "com.tencent.tmgp.gnyx":
                applied = applyProfile("MANUFACTURER", "vivo", "MODEL", "V2243A");
                break;
            default:
                return;
        }
        XposedBridge.log("Game Unlocker V15.1: " + param.packageName
                + (applied ? " profile applied" : " profile incomplete"));
    }

    private static boolean applyProfile(String... properties) {
        boolean applied = true;
        for (int i = 0; i < properties.length; i += 2) {
            if (!setProperty(properties[i], properties[i + 1])) applied = false;
        }
        return applied;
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
            XposedBridge.log("Game Unlocker V15.1: " + key + " unavailable: "
                    + e.getClass().getSimpleName());
            return false;
        }
    }
}
