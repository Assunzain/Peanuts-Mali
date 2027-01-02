package dev.peanuts.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/**
 * Lightweight multi-language helper for Peanuts Mali launcher menus.
 * Supports Follow system (""), English ("en"), and Bahasa Indonesia ("id"),
 * keeping technical terms that belong in English untouched.
 */
public final class I18n {
    private I18n() {}

    private static final String PREF = "peanuts_i18n";
    private static final String KEY = "app_lang";
    public static final String[] CODES = {"", "en", "id"};
    public static final String[] LABELS = {"Follow system / Ikuti sistem", "English", "Bahasa Indonesia"};

    private static String active = "en";
    private static final Map<String, String> ID = new HashMap<>();

    static {
        // Common UI & Settings chrome
        ID.put("Settings", "Pengaturan");
        ID.put("Search settings", "Cari pengaturan");
        ID.put("Close", "Tutup");
        ID.put("Cancel", "Batal");
        ID.put("Default", "Default");
        ID.put("App language", "Bahasa aplikasi");
        ID.put("Language", "Bahasa");
        ID.put("More", "Lainnya");
        ID.put("Advanced", "Advanced");

        // Settings section labels
        ID.put("Library", "Library");
        ID.put("Console", "Konsol");
        ID.put("Graphics", "Grafis");
        ID.put("Controls", "Kontrol");
        ID.put("Screens", "Layar");
        ID.put("Users", "Pengguna");
        ID.put("App", "Aplikasi");
        ID.put("Help", "Bantuan");
        ID.put("Developer", "Developer");
        ID.put("About", "Tentang");

        // Settings section descriptions
        ID.put("Where the app finds your games, the space they take and the time you played.",
                "Tempat aplikasi mencari game, ruang penyimpanan, dan lama waktu bermain.");
        ID.put("What games find on a console of their own: its keys, its firmware, its language and its clock.",
                "Pengaturan konsol yang dibaca game: keys, firmware, bahasa, dan jam.");
        ID.put("For every game. A game's own settings come first.",
                "Berlaku untuk semua game. Pengaturan khusus tiap game tetap diutamakan.");
        ID.put("What each screen shows, where the companion goes, and when the screen stays on.",
                "Isi tampilan tiap layar, posisi companion, dan pengaturan layar tetap menyala.");
        ID.put("Who plays, and the Miis and amiibo games can use.",
                "Profil pemain, Mii, dan amiibo yang bisa digunakan game.");
        ID.put("How the app looks and feels, its pop-ups, its in-game panel, and its updates.",
                "Tampilan, rasa, pop-up, panel in-game, bahasa, dan pembaruan aplikasi.");
        ID.put("Checks for this device, the log, and answers to common questions.",
                "Pemeriksaan perangkat, log, dan jawaban pertanyaan umum.");
        ID.put("For testing and for adb. Leave these as they are unless you were asked to change one.",
                "Untuk pengujian dan adb. Biarkan apa adanya kecuali diminta untuk mengubah.");
        ID.put("The app, the games in it and the people who made it.",
                "Informasi aplikasi, daftar game, dan kredit pembuatnya.");

        // Settings section summaries (tablet hub)
        ID.put("Game, update and DLC folders, builds, space and play time",
                "Folder game, update, DLC, build, penyimpanan, dan waktu bermain");
        ID.put("Keys, firmware, language and the clock",
                "Keys, firmware, bahasa, dan jam");
        ID.put("GPU driver, picture and speed",
                "GPU driver, gambar, dan kecepatan");
        ID.put("Buttons, touch controls and the controller",
                "Tombol, kontrol sentuh, dan controller");
        ID.put("Both screens, the companion, a TV, rotation, keeping the screen on",
                "Dua layar, companion, TV, rotasi, dan layar tetap menyala");
        ID.put("The companion beside the game, a TV, rotation, keeping the screen on",
                "Companion di samping game, TV, rotasi, dan layar tetap menyala");
        ID.put("Users, Miis and amiibo",
                "Pengguna, Miis, dan amiibo");
        ID.put("Home view, theme, haptics, motion, sounds, pop-ups, the in-game panel, updates, Smooth Experience and other apps' sound",
                "Tampilan Home, tema, haptics, motion, suara, pop-up, panel in-game, update, Smooth Experience, dan audio aplikasi lain");
        ID.put("Readiness check, self-test, log and answers",
                "Readiness check, self-test, log, dan tanya jawab");
        ID.put("Advanced, tester settings, adb and Developer view",
                "Advanced, pengaturan tester, adb, dan Developer view");
        ID.put("The app, its games, credits, licenses and Peanuts cracked",
                "Tentang aplikasi, game, kredit, lisensi, dan Peanuts cracked");

        // Group headers
        ID.put("Folders", "Folder");
        ID.put("Builds", "Build");
        ID.put("Space", "Penyimpanan");
        ID.put("Play time", "Waktu bermain");
        ID.put("Keys and firmware", "Keys dan firmware");
        ID.put("Clock", "Jam");
        ID.put("Picture", "Gambar");
        ID.put("Speed", "Kecepatan");
        ID.put("Touch", "Sentuh");
        ID.put("In game", "In-game");
        ID.put("Second screen", "Layar kedua");
        ID.put("Display", "Tampilan");
        ID.put("For your games", "Untuk game kamu");
        ID.put("Look", "Tampilan");
        ID.put("Feel", "Interaksi");
        ID.put("In-game panel", "Panel in-game");
        ID.put("Updates", "Pembaruan");
        ID.put("Account", "Akun");
        ID.put("Extras", "Tambahan");
        ID.put("Checks", "Pemeriksaan");
        ID.put("Questions and logs", "Pertanyaan dan log");
        ID.put("Testing", "Pengujian");

        // Row titles (keep standard technical English terms intact)
        ID.put("Game folder", "Folder game");
        ID.put("Update and DLC folder", "Folder update dan DLC");
        ID.put("Build folder", "Folder build");
        ID.put("Saves folder", "Folder save");
        ID.put("Frontend pictures", "Gambar frontend");
        ID.put("Frontend folder", "Folder frontend");
        ID.put("Add folder", "Tambah folder");
        ID.put("Rescan", "Pindai ulang");
        ID.put("Only while charging", "Hanya saat mengisi daya");
        ID.put("Overnight", "Saat malam");
        ID.put("Ignore PCs", "Abaikan PC");
        ID.put("Load NSP / XCI directly", "Muat NSP / XCI langsung");
        ID.put("Free up space", "Kosongkan ruang");
        ID.put("Storage", "Penyimpanan");
        ID.put("Played", "Dimainkan");
        ID.put("Console language", "Bahasa konsol");
        ID.put("Time of day", "Waktu sistem");
        ID.put("Optimal profile notifications", "Notifikasi profil optimal");
        ID.put("Console mode", "Mode konsol");
        ID.put("Resolution", "Resolusi");
        ID.put("Resolution scale", "Skala resolusi");
        ID.put("CRT filter on the bottom screen", "CRT filter di layar bawah");
        ID.put("Dynamic resolution", "Resolusi dinamis");
        ID.put("Frame rate cap", "Batas FPS");
        ID.put("Frame generation options", "Opsi frame generation");
        ID.put("Use fast cores", "Gunakan core cepat");
        ID.put("Learn shaders while playing", "Pelajari shader saat bermain");
        ID.put("On-screen controller", "Kontrol layar sentuh");
        ID.put("Controller: in-game panel", "Controller: panel in-game");
        ID.put("Quick menu button", "Tombol menu cepat");
        ID.put("Bottom screen", "Layar bawah");
        ID.put("Games without a companion", "Game tanpa companion");
        ID.put("Swap screens", "Tukar layar");
        ID.put("Match main screen brightness", "Samakan kecerahan layar utama");
        ID.put("Companion beside the game", "Companion di samping game");
        ID.put("Companion on a TV", "Companion di TV");
        ID.put("TV and monitors", "TV dan monitor");
        ID.put("Screen rotation", "Rotasi layar");
        ID.put("Arrange screens", "Atur posisi layar");
        ID.put("Keep the screen on while preparing", "Layar tetap menyala saat menyiapkan");
        ID.put("amiibo pictures", "Gambar amiibo");
        ID.put("Home view", "Tampilan Home");
        ID.put("Theme", "Tema");
        ID.put("Motion", "Animasi gerak");
        ID.put("Sounds", "Suara");
        ID.put("Place in games", "Posisi di dalam game");
        ID.put("Pop-up time", "Durasi pop-up");
        ID.put("Pop-up size", "Ukuran pop-up");
        ID.put("Pop-ups at once", "Jumlah pop-up sekaligus");
        ID.put("Pop-up sound", "Suara pop-up");
        ID.put("Mods tab", "Tab Mods");
        ID.put("App update", "Update aplikasi");
        ID.put("Check for updates", "Cek pembaruan");
        ID.put("Beta updates", "Update Beta");
        ID.put("Start screen", "Layar awal");
        ID.put("Preparing graphics notice", "Notifikasi menyiapkan grafis");
        ID.put("Graphics driver notice", "Notifikasi GPU driver");
        ID.put("Play with other apps' sound", "Putar bersamaan audio aplikasi lain");
        ID.put("Questions and answers", "Tanya jawab");
        ID.put("Share log", "Bagikan log");
        ID.put("Send log", "Kirim log");
        ID.put("Tester settings", "Pengaturan tester");
        ID.put("My reports", "Laporan saya");
        ID.put("Report updates", "Pembaruan laporan");

        // ResScale notes
        ID.put("The size the game's picture is drawn at. Above 1x is sharper and heavier, below 1x is lighter. From the next start.",
                "Ukuran gambar yang dirender game. Di atas 1x lebih tajam tapi lebih berat, di bawah 1x lebih ringan. Berlaku saat mulai ulang.");
        ID.put("Minimum 1x for Mortal Kombat 11 to avoid jagged edges. Above 1x is sharper and heavier. From the next start.",
                "Minimal 1x khusus Mortal Kombat 11 agar tidak bergerigi. Di atas 1x lebih tajam tapi lebih berat. Berlaku saat mulai ulang.");
    }

    public static String stored(Context c) {
        return c.getSharedPreferences(PREF, Context.MODE_PRIVATE).getString(KEY, "");
    }

    public static void set(Context c, String code) {
        SharedPreferences sp = c.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        if (code == null || code.isEmpty()) sp.edit().remove(KEY).commit();
        else sp.edit().putString(KEY, code).commit();
        init(c);
    }

    public static void init(Context c) {
        String code = stored(c);
        if (code.isEmpty()) {
            String sys = Locale.getDefault().getLanguage();
            active = ("id".equals(sys) || "in".equals(sys)) ? "id" : "en";
        } else {
            active = "id".equals(code) ? "id" : "en";
        }
    }

    public static boolean isId() { return "id".equals(active); }

    public static String currentLabel(Context c) {
        String code = stored(c);
        for (int i = 0; i < CODES.length; i++) if (CODES[i].equals(code)) return LABELS[i];
        return LABELS[0];
    }

    public static String s(String en) {
        if (en == null || !"id".equals(active)) return en;
        String tr = ID.get(en);
        return tr != null ? tr : en;
    }

    /** Translates the first TextView inside a settings row matching the original English title. */
    public static void translateRow(View v, String originalTitle) {
        if (!isId() || originalTitle == null) return;
        String tr = s(originalTitle);
        if (tr.equals(originalTitle)) return;
        TextView tv = findTitle(v, originalTitle);
        if (tv != null) tv.setText(tr);
    }

    private static TextView findTitle(View v, String match) {
        if (v instanceof TextView) {
            CharSequence t = ((TextView) v).getText();
            if (t != null && match.contentEquals(t)) return (TextView) v;
        }
        if (v instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) v;
            for (int i = 0; i < g.getChildCount(); i++) {
                TextView found = findTitle(g.getChildAt(i), match);
                if (found != null) return found;
            }
        }
        return null;
    }

    /** Opens the language switcher dialog and recreates the Activity when changed. */
    public static void pickLanguage(Activity a, Runnable onChanged) {
        String cur = stored(a);
        int sel = 0;
        for (int i = 0; i < CODES.length; i++) if (CODES[i].equals(cur)) sel = i;
        new Sheet(a).setTitle(s("App language"))
                .setSingleChoiceItems(LABELS, sel, (d, w) -> {
                    set(a, CODES[w]);
                    d.dismiss();
                    if (onChanged != null) onChanged.run();
                })
                .setNegativeButton(s("Cancel"), null)
                .show();
    }
}