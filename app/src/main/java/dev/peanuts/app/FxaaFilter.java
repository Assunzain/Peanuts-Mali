package dev.peanuts.app;

import android.content.Context;
import dev.peanuts.ui.I18n;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * FXAA present anti-aliasing (engine/gfx/vk_android/vka_present.c fxaa_copy, DM_VK_PRESENT_FXAA):
 * 0 = off, 1 = low, 2 = medium, 3 = high. Applied live via ctl.txt while a game is running.
 */
final class FxaaFilter {
    private FxaaFilter() {}

    static final String[] MODES = {
        "Off",
        "Low (light edge smoothing)",
        "Medium (balanced)",
        "High (strong smoothing)"
    };
    static final int OFF = 0;

    static int mode(Context c) { return clamp(Prefs.of(c).getInt("fxaa_mode", OFF)); }
    static void modeDefault(Context c, int m) { Prefs.of(c).edit().putInt("fxaa_mode", m).commit(); }
    static boolean ownMode(Context c, String titleId) { return Prefs.of(c).contains(Prefs.gameKey("fxaa_mode", titleId)); }
    static int mode(Context c, String titleId) { return clamp(Prefs.of(c).getInt(Prefs.gameKey("fxaa_mode", titleId), mode(c))); }
    static void mode(Context c, String titleId, Integer m) {
        if (m == null) Prefs.of(c).edit().remove(Prefs.gameKey("fxaa_mode", titleId)).commit();
        else Prefs.of(c).edit().putInt(Prefs.gameKey("fxaa_mode", titleId), m).commit();
        push(c, titleId);
    }

    static String label(int m) {
        int c = clamp(m);
        if (I18n.isId()) {
            switch (c) {
                case 1: return "Kecil";
                case 2: return "Sedang";
                case 3: return "Besar";
                default: return "Mati";
            }
        }
        return GameSettings.shortName(MODES[c]);
    }

    private static int clamp(int m) { return m >= 0 && m < MODES.length ? m : OFF; }

    static String line(Context c, String titleId) { return "DM_VK_PRESENT_FXAA=" + mode(c, titleId); }

    private static void push(Context c, String titleId) {
        File ext = c.getExternalFilesDir(null);
        if (ext == null) return;
        try (FileWriter w = new FileWriter(new File(ext, "ctl.txt"), true)) {
            w.write("env " + line(c, titleId) + "\n");
        } catch (IOException e) {
            Native.note("[RED] FXAA: the setting could not be sent to the game (" + e.getMessage() + "); it applies at the next start");
        }
    }
}
