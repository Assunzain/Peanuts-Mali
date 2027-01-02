package dev.peanuts.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import java.util.HashMap;
import java.util.Map;

/**
 * Indonesian translations for SettingsHelp descriptions, defaults, row notes/subtitles,
 * and GameSettings labels. Technical terms that belong in English stay in English while
 * their descriptions underneath are written in natural Indonesian.
 */
public final class I18nHelp {
    private I18nHelp() {}

    private static final Map<String, String> HELP_TEXT = new HashMap<>();
    private static final Map<String, String> DEFLT = new HashMap<>();
    private static final Map<String, String> NOTES = new HashMap<>();

    static {
        // ---- Defaults ----
        DEFLT.put("Off", "Mati");
        DEFLT.put("On", "Nyala");
        DEFLT.put("System", "Sistem");
        DEFLT.put("Phone's language", "Bahasa HP");
        DEFLT.put("The phone's clock", "Jam HP");
        DEFLT.put("Each game's own", "Ikuti tiap game");
        DEFLT.put("Fixed, 2x", "Tetap, 2x");
        DEFLT.put("Not set", "Belum diatur");
        DEFLT.put("Not linked", "Belum tertaut");
        DEFLT.put("Landscape", "Lanskap");
        DEFLT.put("Centre", "Tengah");
        DEFLT.put("Top center", "Atas tengah");
        DEFLT.put("3 seconds", "3 detik");
        DEFLT.put("Up to four", "Hingga empat");

        // ---- SettingsHelp descriptions (keyed by original English row title) ----
        // Library
        HELP_TEXT.put("Game folder", "Folder tempat aplikasi mencari game kamu: file NSP, NSZ, XCI, XCZ, .nup, dan folder dump. Semua isinya muncul di Home. Buka untuk menghapus dari daftar; file asli tetap aman.");
        HELP_TEXT.put("Update and DLC folder", "Folder berisi file update dan DLC dalam format NSP atau NSZ yang dicocokkan lewat title ID. Buka untuk menghapus dari daftar; file asli tetap aman.");
        HELP_TEXT.put("Build folder", "Lokasi penyimpanan build baru di memori internal atau kartu SD. Folder pertama menjadi default, dan tiap halaman game bisa memilih folder lain.");
        HELP_TEXT.put("Frontend pictures", "Folder tempat frontend seperti ES-DE atau Cocoon menyimpan cover dan banner. Aplikasi hanya membaca folder ini.");
        HELP_TEXT.put("Saves folder", "Satu folder untuk semua save game (berdasarkan title ID) agar mudah di-sync misalnya lewat Syncthing dan tetap aman saat aplikasi dicopot. Tidak ada file yang dihapus otomatis.");
        HELP_TEXT.put("Frontend folder", "Folder untuk frontend seperti Cocoon. Tiap game yang siap dimainkan mendapat file peluncur kecil di sini.");
        HELP_TEXT.put("Add folder", "Menambahkan folder berisi game, update/DLC, build, save, gambar frontend, atau folder frontend. Bisa menambah beberapa folder sekaligus.");
        HELP_TEXT.put("Folders", "Lokasi file game, pack, dan save untuk satu game tertentu.");
        HELP_TEXT.put("Rescan", "Memindai ulang semua folder untuk game yang baru ditambah atau dihapus saat aplikasi sedang terbuka.");
        HELP_TEXT.put("Load NSP / XCI directly", "Memainkan file NSP dan XCI tanpa kompresi secara langsung tanpa membuat salinan .nup. Menghemat ruang penyimpanan, tetapi file asli dan keys harus tetap ada.");
        HELP_TEXT.put("Free up space", "Menghapus dump asli game yang sudah selesai di-build. Game tetap berjalan dari build. Simpan dump asli jika nanti akan memasang update.");
        HELP_TEXT.put("Storage", "Mencari file sisa atau file lama yang tidak terpakai dan menghapus yang kamu pilih. File save tidak akan pernah ditampilkan.");
        HELP_TEXT.put("Played", "Total waktu bermain semua game di aplikasi ini, dihitung hanya saat game berjalan.");
        HELP_TEXT.put("Only while charging", "Build baru hanya dimulai saat HP sedang mengisi daya. Build yang sedang berjalan tetap lanjut jika charger dilepas.");
        HELP_TEXT.put("Overnight", "Build baru hanya dimulai pukul 23:00–07:00. Di Android 14 ke atas perlu izin Alarms & reminders.");
        HELP_TEXT.put("Ignore PCs", "Mengabaikan informasi builder dari PC lewat adb di halaman Home sampai dimatikan kembali. Perintah adb tetap berjalan.");

        // Console
        HELP_TEXT.put("Keys", "File prod.keys dari konsolmu. Dibutuhkan aplikasi untuk membaca NSP/XCI dan melakukan build game. File tetap tersimpan di dalam aplikasi.");
        HELP_TEXT.put("Firmware", "Firmware konsol dari folder atau file .zip. Dipakai untuk font dan komponen Mii. Gunakan versi yang sama dengan keys.");
        HELP_TEXT.put("Console language", "Bahasa dan wilayah default (misal English, Español, 日本語) untuk semua game. Pengaturan Game language tiap game tetap bisa menimpanya.");
        HELP_TEXT.put("Time of day", "Jam sistem yang dibaca game saat mulai dijalankan berikutnya.");

        // Graphics
        HELP_TEXT.put("GPU driver", "Driver Vulkan yang dipakai menjalankan game: bawaan HP atau driver kustom yang kamu pasang. Tiap game bisa memilih driver sendiri.");
        HELP_TEXT.put("SoC Auto-Optimization", "Mendeteksi SoC Mali dan kapasitas RAM untuk menerapkan tuning default yang aman per game. Pengaturan manual dan env.txt tetap prioritas utama.");
        HELP_TEXT.put("Optimal profile notifications", "Menampilkan notifikasi toast singkat saat profil SoC optimal diterapkan ketika game dijalankan.");
        HELP_TEXT.put("Console mode", "Docked merender seperti di TV (hingga 1080p). Handheld merender seperti layar konsol (hingga 720p) sehingga lebih ringan.");
        HELP_TEXT.put("Resolution", "Ukuran resolusi dasar untuk game yang mendukung pilihan resolusi.");
        HELP_TEXT.put("Resolution scale", "Menggambar gambar game pada kelipatan ukuran yang diminta game. Di atas 1x lebih tajam dan lebih berat untuk GPU, di bawah 1x lebih ringan. Berlaku saat mulai ulang.");
        HELP_TEXT.put("Upscaler", "Metode pembesaran gambar ke layar. FSR dan SGSR sekaligus menajamkan gambar, filter biasa hanya memperbesar.");
        HELP_TEXT.put("FSR sharpness", "Tingkat ketajaman RCAS pada FSR (satuan stops: 0.0 paling tajam, 0.25 default AMD, di bawah 0 mematikan RCAS).");
        HELP_TEXT.put("CRT filter", "Menampilkan efek layar CRT: scanlines, mask aperture-grille, dan vignette melengkung. Bisa diubah langsung dari menu cepat.");
        HELP_TEXT.put("CRT filter on the bottom screen", "Menerapkan efek CRT filter yang sama pada layar companion di layar bawah (Android 13 ke atas).");
        HELP_TEXT.put("Dynamic resolution", "Mengizinkan game menurunkan resolusi sementara saat adegan berat agar FPS tetap stabil.");
        HELP_TEXT.put("Frame rate cap", "Batas FPS tertinggi untuk game. Batas lebih rendah menghemat baterai dan menjaga suhu perangkat.");
        HELP_TEXT.put("Frame generation", "Membuat frame tambahan di antara frame asli agar gerakan lebih mulus dengan sedikit tambahan input delay. ZeroFG sudah bawaan; LSFG memerlukan Lossless.dll milikmu.");
        HELP_TEXT.put("Frame generation options", "Mengatur target FPS, kelipatan frame, ukuran estimasi gerak untuk LSFG, serta memilih file Lossless.dll.");
        HELP_TEXT.put("Use fast cores", "Menjauhkan thread terberat game dari core kecil prosesor. Lebih kencang, sedikit lebih hangat.");
        HELP_TEXT.put("Learn shaders while playing", "Mengingat efek shader saat bermain dan menyiapkannya sebelum pembukaan berikutnya agar objek tidak telat muncul.");
        HELP_TEXT.put("Overlay", "Menampilkan FPS dan info performa lain di atas layar game. Ketuk baris ini untuk memilih data yang ditampilkan.");

        // Controls
        HELP_TEXT.put("Controllers", "Mengatur tiap pemain dan controller: pemetaan tombol, stick, dan rumble. Disimpan terpisah untuk tiap controller.");
        HELP_TEXT.put("On-screen controller", "Kontrol sentuh di atas game: tata letak, waktu tampil, ukuran, transparansi, dan getaran.");
        HELP_TEXT.put("Controller: in-game panel", "Cara membuka menu in-game lewat controller (tekan: menu game, tahan: menu cepat) atau geser tepi kiri/kanan layar.");
        HELP_TEXT.put("Quick menu button", "Tombol khusus untuk langsung membuka menu cepat di dalam game.");

        // Screens
        HELP_TEXT.put("Bottom screen", "Pada perangkat layar ganda: menampilkan kartu game dan tombol Play di layar bawah. Mati akan menyerahkan layar tersebut ke Android.");
        HELP_TEXT.put("Games without a companion", "Tampilan layar kedua untuk game tanpa companion: layar Android, statistik langsung, atau cover game.");
        HELP_TEXT.put("Swap screens", "Menjalankan game di layar lain dan companion di layar ini. Berlaku saat mulai game berikutnya.");
        HELP_TEXT.put("Match main screen brightness", "Menyamakan kecerahan layar companion dengan layar utama.");
        HELP_TEXT.put("Companions", "Halaman pendamping khusus game (peta, item, statistik) yang tampil saat bermain. Kelola atau impor dari .dsmod.zip tanpa internet.");
        HELP_TEXT.put("Companion beside the game", "Pada perangkat satu layar dengan controller terhubung, game dan companion berbagi layar secara berdampingan.");
        HELP_TEXT.put("Companion on a TV", "Menampilkan companion di TV/monitor eksternal saat bermain di perangkat ini.");
        HELP_TEXT.put("TV and monitors", "Mengatur output ke TV atau monitor yang terhubung (kabel atau nirkabel).");
        HELP_TEXT.put("Screen rotation", "Memilih apakah layar terkunci di lanskap atau mengikuti rotasi HP.");
        HELP_TEXT.put("Arrange screens", "Menggeser posisi layar game saat ada bar hitam, atau mengatur ukuran game & companion.");
        HELP_TEXT.put("Keep the screen on while preparing", "Menjaga layar tetap menyala saat game sedang di-prepare di Home agar proses tidak dihentikan sistem.");

        // Users
        HELP_TEXT.put("Users", "Daftar pengguna konsol, masing-masing memiliki save sendiri.");
        HELP_TEXT.put("Miis", "Membuat karakter Mii yang akan muncul di game yang mendukungnya.");
        HELP_TEXT.put("amiibo", "Memungkinkan game membaca amiibo virtual tanpa figur fisik atau keys. Pengaturan khusus game tetap diprioritaskan.");
        HELP_TEXT.put("amiibo pictures", "Jika aktif, mengunduh gambar amiibo dari AmiiboAPI di GitHub dan menyimpannya di perangkat.");

        // App
        HELP_TEXT.put("Home view", "Tata letak game di Home: Grid, Row, Compact, Carousel, atau Covers.");
        HELP_TEXT.put("Haptics", "Umpan balik getar saat menekan menu aplikasi.");
        HELP_TEXT.put("Theme", "Tampilan latar dan warna aplikasi pada kedua layar. Tidak mengubah tampilan game.");
        HELP_TEXT.put("Motion", "Animasi transisi dan latar bergerak di dalam aplikasi.");
        HELP_TEXT.put("Sounds", "Suara klik lembut di aplikasi dan menu in-game.");
        HELP_TEXT.put("Pop-ups", "Pesan singkat di atas game dan di dalam aplikasi.");
        HELP_TEXT.put("Place in games", "Posisi munculnya pop-up saat bermain game.");
        HELP_TEXT.put("Pop-up time", "Lama tampil pop-up sebelum menghilang otomatis.");
        HELP_TEXT.put("Pop-up size", "Ukuran teks dan kotak pop-up.");
        HELP_TEXT.put("Pop-ups at once", "Jumlah maksimal pop-up yang tampil bersamaan.");
        HELP_TEXT.put("Pop-up sound", "Memutar suara lembut saat pop-up muncul (hanya jika Sounds aktif).");
        HELP_TEXT.put("Mods tab", "Menampilkan tab Cheats dan Mods pada menu cepat saat game berjalan.");
        HELP_TEXT.put("App update", "Info pembaruan aplikasi, unduhan, dan instalasi. Game, build, save, mods, dan pengaturan tetap aman.");
        HELP_TEXT.put("Check for updates", "Mencari versi terbaru aplikasi di GitHub.");
        HELP_TEXT.put("Beta updates", "Menawarkan rilis pra-rilis (beta) dari GitHub sebelum menjadi rilis penuh.");
        HELP_TEXT.put("Changelog", "Daftar perubahan versi aplikasi saat ini dari GitHub (disimpan offline setelah dimuat sekali).");
        HELP_TEXT.put("Build kits", "Paket konfigurasi build game (pengaturan, daftar shader, dan fix). Diperiksa tanda tangannya sebelum dipakai.");
        HELP_TEXT.put("Mod kits", "Alat konversi mod seperti CTGP Deluxe agar cocok dengan versi game kamu.");
        HELP_TEXT.put("Smooth Experience", "Menjalankan game tanpa detail teknis: menampilkan cover dan ikon kacang sebagai pengganti baris log.");
        HELP_TEXT.put("Start screen", "Bagian dari Smooth Experience: menampilkan cover game sebagai pengganti log saat memulai.");
        HELP_TEXT.put("Preparing graphics notice", "Bagian dari Smooth Experience: menyembunyikan notifikasi saat grafis disiapkan di latar belakang.");
        HELP_TEXT.put("Graphics driver notice", "Bagian dari Smooth Experience: menyembunyikan notifikasi saat GPU driver melewatkan bagian gambar.");
        HELP_TEXT.put("Play with other apps' sound", "Jika aktif, musik atau video dari aplikasi lain tetap berputar bersamaan saat bermain game.");

        // Help & Account
        HELP_TEXT.put("Readiness check", "Memeriksa kesiapan perangkat: Android, RAM, izin file, GPU driver, dan kebutuhan tiap game.");
        HELP_TEXT.put("Graphics self-test", "Menjalankan uji gambar singkat tanpa game untuk memastikan GPU dan driver bekerja normal.");
        HELP_TEXT.put("Questions and answers", "Jawaban pertanyaan umum dan panduan solusi jika terjadi masalah (membuka browser).");
        HELP_TEXT.put("Share log", "Membagikan log terbaru dari sesi bermain atau build untuk laporan bug.");
        HELP_TEXT.put("Send log", "Mengirim laporan beserta log terbaru ke peanuts-native.dev.");
        HELP_TEXT.put("My reports", "Daftar laporanmu di peanuts-native.dev beserta status dan balasan.");
        HELP_TEXT.put("Report updates", "Memeriksa laporanmu sekali sehari dan memberi notifikasi saat ada balasan atau perbaikan.");
        HELP_TEXT.put("peanuts-native.dev", "Menautkan akun pengguna ke peanuts-native.dev untuk mengirim laporan dan log.");

        // Developer
        HELP_TEXT.put("Advanced", "Semua switch lanjutan yang tersedia di host, dikelompokkan per kategori dengan pencarian. Nilai awal Auto.");
        HELP_TEXT.put("Tester settings", "Menampilkan opsi pengujian tambahan di pengaturan game.");
        HELP_TEXT.put("ADB control (debug)", "Mengizinkan perintah adb untuk menambah game, menjalankan Prepare, dan memasang GPU driver. Aktifkan hanya saat memakai adb.");
        HELP_TEXT.put("Developer view", "Menampilkan pesan teknis untuk tester dan istilah tool di menu in-game.");

        // ---- Common row subtitles / notes (Ui.Setting.note & GameSettings) ----
        NOTES.put("How far the phone's gyro turns the aim; from the next start",
                "Seberapa jauh giroskop HP menggerakkan bidikan; berlaku saat mulai ulang");
        NOTES.put("What the game's GPU timestamps measure: per segment lets its dynamic resolution see the real GPU time",
                "Apa yang diukur GPU timestamp: per segment membuat resolusi dinamis membaca waktu GPU asli");
        NOTES.put("The size the game's picture is drawn at. Above 1x is sharper and heavier, below 1x is lighter. From the next start.",
                "Ukuran gambar yang dirender game. Di atas 1x lebih tajam tapi lebih berat, di bawah 1x lebih ringan. Berlaku saat mulai ulang.");
        NOTES.put("Minimum 1x for Mortal Kombat 11 to avoid jagged edges. Above 1x is sharper and heavier. From the next start.",
                "Minimal 1x khusus Mortal Kombat 11 agar tidak bergerigi. Di atas 1x lebih tajam tapi lebih berat. Berlaku saat mulai ulang.");
        NOTES.put("A row's name, a word of what it does or its value. Advanced's switches are found too.",
                "Cari berdasarkan nama menu, deskripsi, atau nilainya. Switch di Advanced juga ikut dicari.");
        NOTES.put("Nothing matches. Try another word, or a word of what the setting does.",
                "Tidak ada yang cocok. Coba kata lain atau deskripsi fungsinya.");

        // GameSettings row titles & labels (keep technical English names in English)
        NOTES.put("Window", "Jendela");
        NOTES.put("3D scene", "Adegan 3D");
        NOTES.put("Motion clarity", "Motion clarity");
        NOTES.put("Aspect ratio", "Rasio aspek");
        NOTES.put("Hold 60 fps", "Tahan 60 fps");
        NOTES.put("Full game speed", "Kecepatan penuh");
        NOTES.put("Full vegetation", "Vegetasi penuh");
        NOTES.put("Hidden layers off", "Matikan layer tersembunyi");
        NOTES.put("Game language", "Bahasa game");
        NOTES.put("Button mapping", "Pemetaan tombol");
        NOTES.put("Controller layout", "Tata letak controller");
        NOTES.put("Motion sensitivity", "Sensitivitas gerak");
        NOTES.put("Pause on return", "Jeda saat kembali");
        NOTES.put("Advanced switches", "Switch lanjutan");
        NOTES.put("Close matches", "Hasil mirip");
        NOTES.put("16:9 (as shipped)", "16:9 (bawaan)");

        // GameAreas descriptions & subtitles (per-game pages)
        NOTES.put("How the game is drawn and how fast it runs. What is not set here follows Settings.",
                "Bagaimana game digambar dan seberapa cepat berjalan. Yang tidak diatur di sini mengikuti Pengaturan.");
        NOTES.put("Cheats and mods you added from this device. A cheat works at once in the game, a mod from its next start.",
                "Cheats dan mods yang kamu tambahkan dari perangkat ini. Cheat langsung aktif, mod berlaku saat mulai ulang.");
        NOTES.put("The game's saves: back one up, bring one back, or give it to another user.",
                "Save game: cadangkan, pulihkan, atau salin ke pengguna lain.");
        NOTES.put("The game's own switches and its language. Most apply from the next start.",
                "Pengaturan khusus game dan bahasanya. Sebagian besar berlaku saat mulai ulang.");
        NOTES.put("Rumble, buttons and motion for this game. What is not set here follows Settings.",
                "Getaran, tombol, dan gerak khusus game ini. Yang tidak diatur mengikuti Pengaturan.");
        NOTES.put("Your amiibo and every one this game uses: what each does here, the game's data on it, and Import.",
                "Daftar amiibo milikmu dan yang didukung game ini, data di dalamnya, serta tombol Impor.");
        NOTES.put("The second screen's page made for this game, and what that screen shows while it runs.",
                "Halaman companion layar kedua khusus game ini dan tampilannya saat bermain.");
        NOTES.put("Makes the game from your files: the base, its update and DLC, where it goes and how long it takes.",
                "Membuat build game dari file milikmu (base, update, DLC), lokasi simpan, dan estimasi waktu.");
        NOTES.put("The game's files, its pack, its folders and its shortcut.",
                "File game, pack, folder, dan pintasan layar utama.");
        NOTES.put("Your play time, the newest log for a bug report, and the game's details.",
                "Waktu bermain, log terbaru untuk laporan bug, dan detail game.");
        NOTES.put("Everything about playing this game over the internet: online play with Nextendo, who plays, and why it may be off.",
                "Semua pengaturan main online lewat internet dengan Nextendo, daftar pemain, dan statusnya.");
        NOTES.put("For testing and troubleshooting. Each switch starts at Auto.",
                "Untuk pengujian dan pemecahan masalah. Semua switch dimulai pada Auto.");

        // GameAreas & extra dialog/settings subtitles
        NOTES.put("Atmosphère, Eden or Ryujinx cheats for this game's build: a .txt, a .zip or a folder",
                "Cheats Atmosphère, Eden, atau Ryujinx untuk build game ini (.txt, .zip, atau folder)");
        NOTES.put("These are kept when the app is updated. Picking a folder never moves, copies or deletes anything without asking.",
                "Pengaturan ini tetap tersimpan saat aplikasi diperbarui. Memilih folder tidak memindah, menyalin, atau menghapus file tanpa izin.");
        NOTES.put("Use the same Internet setting as the PC host. A room code is required when this is on.",
                "Gunakan pengaturan internet yang sama dengan PC host. Kode room diperlukan jika aktif.");
        NOTES.put("Saved for next time, including when Link Play is off. Applies at the game's next start. In the game: PC > Link Play > Local connection > Visit.",
                "Disimpan untuk pembukaan berikutnya, termasuk saat Link Play mati. Di dalam game: PC > Link Play > Local connection > Visit.");

        // AboutPage
        NOTES.put("Overview", "Ringkasan");
        NOTES.put("Games", "Game");
        NOTES.put("Credits", "Kredit");
        NOTES.put("Licenses", "Lisensi");
        NOTES.put("Made by", "Dibuat oleh");
        NOTES.put("Contributors", "Kontributor");
        NOTES.put("Everyone on GitHub", "Semua kontributor di GitHub");
        NOTES.put("Thanks to everyone who tested a game on their device and wrote what they saw.",
                "Terima kasih untuk semua yang telah menguji game di perangkat mereka dan melaporkan hasilnya.");
        NOTES.put("Built on", "Dibangun di atas");
        NOTES.put("In this app", "Di aplikasi ini");
        NOTES.put("Signed build kits", "Build kit bertanda tangan");
        NOTES.put("The list of games is not in this build.", "Daftar game tidak tersedia di build ini.");

        // SetupPage
        NOTES.put("Setting up Peanuts Native", "Menyiapkan Peanuts Mali");
        NOTES.put("WELCOME", "SELAMAT DATANG");
        NOTES.put("Set up", "Mulai");
        
        // SetupPage steps 1–5 & Done (2593199–2593203.jpg)
        NOTES.put("Allow file access", "Izinkan akses file");
        NOTES.put("The app reads your games and your firmware where you keep them, on this device or an SD card. Android asks for this once.",
                "Aplikasi membaca game dan firmware dari lokasimu (memori internal atau kartu SD). Android meminta izin ini sekali saja.");
        NOTES.put("Allow access", "Izinkan akses");
        NOTES.put("File access allowed", "Akses file diizinkan");
        NOTES.put("Add your keys", "Tambah keys kamu");
        NOTES.put("The prod.keys of your own console. The app opens NSP and XCI files with them; they never leave this device.",
                "File prod.keys dari konsolmu sendiri. Dipakai untuk membaca file NSP dan XCI; tidak pernah keluar dari perangkat ini.");
        NOTES.put("Choose prod.keys", "Pilih prod.keys");
        NOTES.put("prod.keys added", "prod.keys ditambahkan");
        NOTES.put("Add your firmware", "Tambah firmware kamu");
        NOTES.put("Games take their fonts from it, Miis their parts. The same version as your keys.",
                "Dipakai untuk font game dan komponen Mii. Gunakan versi yang sama dengan keys.");
        NOTES.put("A folder", "Folder");
        NOTES.put("Its NCA files, unpacked", "File NCA yang sudah diekstrak");
        NOTES.put("A .zip file", "File .zip");
        NOTES.put("As it comes", "Langsung tanpa ekstrak");
        NOTES.put("Where are your games?", "Di mana game kamu berada?");
        NOTES.put("Every folder with NSP, NSZ, XCI, XCZ, .nup files or dump folders. Add each place you keep games.",
                "Semua folder berisi file NSP, NSZ, XCI, XCZ, .nup, atau folder dump. Tambahkan semua lokasi penyimpanan game.");
        NOTES.put("Use Download", "Pakai Download");
        NOTES.put("Use the Games folder", "Pakai folder Games");
        NOTES.put("Updates and DLC in a folder of their own? Add it too",
                "Update dan DLC di folder terpisah? Tambahkan juga");
        NOTES.put("Keep your games up to date?", "Selalu perbarui game?");
        NOTES.put("New games and fixes come as small build kits, without an app update. The app asks before it changes a game.",
                "Dukungan game baru dan perbaikan hadir lewat build kit kecil tanpa perlu update aplikasi. Aplikasi akan bertanya dulu sebelum mengubah game.");
        NOTES.put("Look for new kits", "Cari kit baru");
        NOTES.put("Once a day on Wi-Fi, from peanuts-kits on GitHub",
                "Sekali sehari lewat Wi-Fi, dari peanuts-kits di GitHub");
        NOTES.put("Every kit is signed, and the app checks it before it uses it.",
                "Setiap kit memiliki tanda tangan digital dan diperiksa terlebih dahulu sebelum dipakai.");
        NOTES.put("ALL SET", "SELESAI");
        NOTES.put("All set", "Selesai");
        NOTES.put("Looking for your games", "Mencari game kamu");
        NOTES.put("Your games are set up", "Game kamu sudah siap");

        // Home chips & cover badges (2593205.jpg)
        NOTES.put("New", "Baru");

        // LibrarySettings alternate toggle states (2593218.jpg)
        NOTES.put("Pages for your games on the second screen",
                "Halaman pendamping game di layar kedua");
        NOTES.put("Off: imports into a .nup copy",
                "Mati: mengimpor menjadi salinan .nup");
        NOTES.put("Off. Tap to follow the system's touch feedback setting again.",
                "Mati. Ketuk untuk mengikuti pengaturan getar sentuh sistem.");
        NOTES.put("System: follows Android's animation setting. Tap for reduced motion (fades and progress only).",
                "Sistem: mengikuti pengaturan animasi Android. Ketuk untuk mengurangi animasi.");
        NOTES.put("On: soft sounds for each step, choice and Play. Silent when Android's touch sounds are off or the phone is on silent.",
                "Nyala: suara klik lembut di aplikasi dan tombol Main. Diam jika suara sentuh HP mati atau mode senyap.");
        NOTES.put("On: music or a video keeps playing beside the game.",
                "Nyala: musik atau video tetap berputar bersamaan saat bermain game.");
        NOTES.put("On: messages for testers and the in-game menu's tool words show. Tap to turn them off.",
                "Nyala: pesan teknis tester dan istilah tool di menu in-game ditampilkan. Ketuk untuk mematikan.");
        // Mod kits sheet (2593271.jpg)
        NOTES.put("A mod kit converts a whole mod, such as CTGP Deluxe, for your version of the game. The app brings mod kits. Newer versions are downloaded only when you allow it, and an installed mod changes only when you update it in the game's Mods & Cheats.",
                "Mod kit mengonversi keseluruhan mod (seperti CTGP Deluxe) agar cocok dengan versi game kamu. Versi terbaru hanya diunduh jika kamu mengizinkannya, dan mod yang terpasang hanya berubah saat kamu memperbaruinya di menu Mods & Cheats.");
        NOTES.put("Check now", "Cek sekarang");
        NOTES.put("Use a kit file…", "Gunakan file kit…");
        NOTES.put("Use a kit file...", "Gunakan file kit...");
        NOTES.put("A mod kit downloaded on another device", "Mod kit yang diunduh di perangkat lain");
        // Build kits page (KitsPage.java — 2593286.jpg)
        NOTES.put("Download", "Unduh");
        NOTES.put("Downloading", "Mengunduh");
        NOTES.put("All games", "Semua game");
        NOTES.put("My games", "Game saya");
        NOTES.put("Import a file", "Impor file");
        NOTES.put(".pnk or older .zip", ".pnk atau .zip lama");
        NOTES.put("Update all", "Perbarui semua");
        NOTES.put("Nothing to do", "Tidak ada pembaruan");
        NOTES.put("Needs internet", "Perlu internet");
        NOTES.put("No internet", "Tidak ada internet");
        NOTES.put("Not checked yet", "Belum diperiksa");
        NOTES.put("Just now", "Baru saja");
        NOTES.put("Looking at GitHub", "Memeriksa GitHub");
        NOTES.put("Files", "File");
        NOTES.put("Downloaded, not in use yet", "Sudah diunduh, belum dipakai");
        NOTES.put("Not installed", "Belum dipasang");
        NOTES.put("Not on this device yet", "Belum ada di perangkat ini");
        NOTES.put("Use", "Pakai");
        NOTES.put("Get", "Ambil");
        NOTES.put("What builds your games. New ones are not looked for",
                "Alat build game. Pembaruan tidak dicari otomatis");
        NOTES.put("Games you do not have yet", "Game yang belum kamu miliki");
        NOTES.put("No game with that name", "Tidak ada game dengan nama itu");
        NOTES.put("Try a part of it", "Coba kata kunci lain");
        NOTES.put("Everything is up to date", "Semua sudah terbaru");
        NOTES.put("The app looks again tomorrow", "Aplikasi akan memeriksa lagi besok");
        NOTES.put("Nothing waits", "Tidak ada yang menunggu");
        NOTES.put("Every kit here works with this app", "Semua kit di sini cocok dengan aplikasi ini");
        NOTES.put("Nothing from a file", "Tidak ada kit dari file");
        NOTES.put("Import a file puts it here", "Gunakan Impor file untuk menambahkannya");
        NOTES.put("No games yet", "Belum ada game");
        NOTES.put("Nothing to show yet", "Belum ada yang ditampilkan");
        NOTES.put("Check now looks what is there", "Ketuk Cek sekarang untuk memeriksa");

        // Download kits sheet (2593287.jpg)
        NOTES.put("Download kits", "Unduh kits");
        NOTES.put("New kits and updates, once a day", "Kit baru dan pembaruan, sekali sehari");
        NOTES.put("Only when I build", "Hanya saat build");
        NOTES.put("A game gets its kit when you build it", "Game mengunduh kit-nya saat proses build");
        NOTES.put("Nothing is looked for or downloaded by itself", "Tidak mencari atau mengunduh otomatis");
        NOTES.put("Kits for the next app too", "Kit untuk versi aplikasi berikutnya");
        NOTES.put("They wait here and are used after its update", "Disimpan di sini dan dipakai setelah aplikasi diperbarui");
        NOTES.put("Use mobile data", "Gunakan data seluler");
        NOTES.put("Off, they load on Wi-Fi only", "Mati, hanya mengunduh lewat Wi-Fi");
        NOTES.put("Your own Switch games, built specifically for your Mali device. Five short steps: file access, your keys, your firmware, your games and their updates.",
                "Game Switch kamu sendiri, dibuat khusus untuk perangkat Mali kamu. Lima langkah singkat: akses file, keys, firmware, folder game, dan pembaruannya.");
        NOTES.put("Keys, firmware and folders stay on this device.",
                "Keys, firmware, dan folder tetap tersimpan di perangkat ini.");
        NOTES.put("Android opens its page for this app: turn the switch on, then come back here.",
                "Android akan membuka halaman izin aplikasi: aktifkan sakelar, lalu kembali ke sini.");
        NOTES.put("Continue", "Lanjutkan");
        NOTES.put("Skip", "Lewati");
        NOTES.put("Back", "Kembali");
        NOTES.put("Done", "Selesai");
        NOTES.put("Allow", "Izinkan");
        NOTES.put("Open settings", "Buka pengaturan");
        NOTES.put("Pick folder", "Pilih folder");
        NOTES.put("Import", "Impor");

        // InGamePanel / common in-game actions
        NOTES.put("Resume", "Lanjutkan");
        NOTES.put("Restart", "Mulai ulang");
        NOTES.put("Exit", "Keluar");
        NOTES.put("Quit game", "Keluar dari game");
        NOTES.put("Screenshot", "Tangkapan layar");
        NOTES.put("Back up save", "Cadangkan save");
        NOTES.put("Save backup", "Cadangan save");
        NOTES.put("Quick menu", "Menu cepat");
        NOTES.put("Game menu", "Menu game");
        NOTES.put("General", "Umum");
        NOTES.put("Audio", "Audio");
        NOTES.put("Volume", "Volume");
        NOTES.put("Mute", "Bisukan");
        NOTES.put("Unmute", "Bunyikan");
        NOTES.put("Show FPS", "Tampilkan FPS");
        NOTES.put("Hide overlay", "Sembunyikan overlay");
        NOTES.put("Show overlay", "Tampilkan overlay");
        NOTES.put("Arrange screens", "Atur posisi layar");
        NOTES.put("Stretch", "Regangkan");
        NOTES.put("Fit", "Pas");

        // DriverActivity
        NOTES.put("On this phone", "Di perangkat ini");
        NOTES.put("Add a driver", "Tambah driver");
        NOTES.put("From a file", "Dari file");
        NOTES.put("In the app's driver folder.", "Ada di folder driver aplikasi.");
        NOTES.put("Install", "Pasang");
        NOTES.put("Remove", "Hapus");
        NOTES.put("Try again", "Coba lagi");
        NOTES.put("Show older releases", "Tampilkan rilis lama");

        // UpdatePage
        NOTES.put("Update", "Pembaruan");
        NOTES.put("What's new", "Yang baru");
        NOTES.put("You can leave this page. The download goes on while the app is open.",
                "Kamu bisa meninggalkan halaman ini. Unduhan tetap berjalan selama aplikasi terbuka.");
        NOTES.put("The notes could not be shown. They are on the release page.",
                "Catatan rilis tidak dapat ditampilkan. Lihat langsung di halaman rilis.");

        // UsersPage
        NOTES.put("Add a user", "Tambah pengguna");
        NOTES.put("Change picture", "Ganti foto");
        NOTES.put("Show saves", "Lihat save");
        NOTES.put("Remove user", "Hapus pengguna");
        NOTES.put("No saves yet. Each game keeps a save for every user.",
                "Belum ada save. Tiap game menyimpan save terpisah untuk setiap pengguna.");
        // GamePage: Graphics (2592940.jpg)
        NOTES.put("Handheld", "Handheld");
        NOTES.put("The picture size the game draws at, as on a Switch. Handheld also turns on the game's touch screen. From the next start; while the game runs, its in-game panel changes it at once.", "Ukuran gambar yang dirender game seperti di konsol Switch. Mode Handheld juga mengaktifkan layar sentuh game. Berlaku saat mulai ulang; bisa diubah langsung lewat panel in-game.");
        NOTES.put("Stretch to screen", "Regangkan ke layar");
        NOTES.put("The in-game panel changes the upscaler and the window while the game runs; the rest applies at the next start.", "Panel in-game mengubah upscaler dan jendela saat game berjalan; pengaturan lainnya berlaku saat mulai ulang.");
        NOTES.put("Game owned", "Bawaan game");
        NOTES.put("The in-game panel changes the frame rate cap, Hold 60 fps, Full game speed and frame generation while the game runs.", "Panel in-game mengubah batas FPS, Tahan 60 fps, Kecepatan penuh, dan frame generation saat game berjalan.");
        NOTES.put("Off", "Mati"); NOTES.put("On", "Nyala"); NOTES.put("MORE", "LAINNYA");
        // GamePage: Mods & Cheats (2592942.jpg)
        NOTES.put("Show in the game", "Tampilkan di dalam game");
        NOTES.put("The Cheats and Mods tabs in the quick menu", "Tab Cheats dan Mods di menu cepat");
        NOTES.put("No cheats yet", "Belum ada cheats"); NOTES.put("+ Add", "+ Tambah");
        NOTES.put("A cheat switches at once in a running game and is kept for the next start. Cheated values are stored when the game saves.", "Cheat langsung aktif saat game berjalan dan tetap tersimpan. Nilai cheat akan ikut tersimpan saat game melakukan save.");
        // GamePage: Saves (2592943.jpg)
        NOTES.put("Back up saves", "Cadangkan save"); NOTES.put("Restore saves", "Pulihkan save");
        NOTES.put("From a backup; the current save is backed up first", "Dari cadangan; save saat ini dicadangkan terlebih dahulu");
        NOTES.put("Import save", "Impor save"); NOTES.put("A .zip or a save folder", "File .zip atau folder save");
        NOTES.put("Delete save data", "Hapus data save"); NOTES.put("Backed up first; the game starts from the beginning", "Dicadangkan dulu; game akan dimulai dari awal");
        // GamePage: Game options (2592944.jpg)
        NOTES.put("Cover", "Cover"); NOTES.put("From the game", "Dari game"); NOTES.put("Banner", "Banner"); NOTES.put("None", "Tidak ada");
        NOTES.put("PICTURES", "GAMBAR");
        NOTES.put("Pictures from this device. They stay in the app and only change how the game is shown. Settings › Library › Add folder › Frontend pictures takes them from ES-DE or Cocoon.", "Gambar dari perangkat ini. Tersimpan di aplikasi dan hanya mengubah tampilan game. Pengaturan › Library › Tambah folder › Gambar frontend mengambilnya dari ES-DE atau Cocoon.");
        NOTES.put("No amiibo: the game finds none, as before", "Tanpa amiibo: game tidak mendeteksi amiibo");
        NOTES.put("These apply at the next start.", "Perubahan berlaku saat game mulai ulang.");
        // GamePage: Controls (2592945.jpg)
        NOTES.put("The controller, or the phone without one", "Getaran pada controller, atau HP jika tanpa controller");
        NOTES.put("As for all games", "Ikuti pengaturan semua game");
        // GamePage: Companion (2592946.jpg)
        NOTES.put("Up to date", "Sudah terbaru"); NOTES.put("Show the companion", "Tampilkan companion");
        NOTES.put("On the second screen, a TV or beside the game", "Di layar kedua, TV, atau di samping game");
        // GamePage: Build (2592947.jpg)
        NOTES.put("An add-on found", "Add-on ditemukan"); NOTES.put("Build with it", "Build sekalian"); NOTES.put("Not now", "Nanti saja"); NOTES.put("Rebuild", "Rebuild");
        NOTES.put("Built with this app version.", "Sudah di-build dengan versi aplikasi ini.");
        NOTES.put("Makes again what no longer fits this app version, and updates the dual-screen companion. It keeps the game's .nup and is quick when little changed.", "Membuat ulang bagian yang tidak cocok dengan versi aplikasi ini dan memperbarui companion layar ganda. File .nup tetap disimpan dan prosesnya cepat jika hanya sedikit perubahan.");
        NOTES.put("GAME FILES", "FILE GAME"); NOTES.put("Made from your game files before", "Dibuat dari file game sebelumnya");
        NOTES.put("The newest found", "Versi terbaru ditemukan"); NOTES.put("Choose another", "Pilih lain"); NOTES.put("Choose", "Pilih");
        NOTES.put("KIT AND COMPANION", "KIT DAN COMPANION"); NOTES.put("Build kit", "Build kit");
        // GamePage: Files (2592948.jpg)
        NOTES.put("No DLC", "Tanpa DLC"); NOTES.put("PACK", "PACK"); NOTES.put("Export pack…", "Ekspor pack…");
        NOTES.put("One .zip, into a folder you pick", "Satu file .zip ke folder pilihanmu"); NOTES.put("Import pack…", "Impor pack…");
        NOTES.put("A .zip or a pack folder", "File .zip atau folder pack"); NOTES.put("ON THIS DEVICE", "DI PERANGKAT INI");
        NOTES.put("Game, pack and save folders", "Folder game, pack, dan save"); NOTES.put("Add to home screen", "Tambah ke layar utama");
        NOTES.put("A shortcut that starts this game", "Pintasan untuk langsung membuka game ini"); NOTES.put("Remove from list", "Hapus dari daftar");
        NOTES.put("DRIVER", "DRIVER"); NOTES.put("PICTURE", "GAMBAR"); NOTES.put("SPEED", "KECEPATAN");
        // Settings › Bantuan (2592988.jpg)
        NOTES.put("Can this phone run your games?", "Apakah HP ini bisa menjalankan game kamu?");
        NOTES.put("Needs no game", "Tidak memerlukan game");
        NOTES.put("Building, playing, updating and what to try when something fails (opens the browser)", "Cara build, bermain, update, dan solusi jika ada masalah (membuka browser)");
        NOTES.put("The newest log", "Log terbaru");
        // Settings › Aplikasi (2592987.jpg)
        NOTES.put("What builds your games, up to date", "Alat build game, sudah terbaru");
        NOTES.put("Pages for your games beside them, or in the in-game menu", "Halaman pendamping game di samping layar atau di menu in-game");
        NOTES.put("System: follows Android's touch feedback setting. Tap to turn the app's own haptics off.", "Sistem: mengikuti pengaturan getar sentuh Android. Ketuk untuk mematikan haptics aplikasi.");
        NOTES.put("Reduced: fades and progress only. Tap to follow the system's animation setting again.", "Dikurangi: hanya animasi pudar & progres. Ketuk untuk mengikuti pengaturan animasi sistem.");
        NOTES.put("Off. Tap for soft sounds on each step, choice and Play, here and in the in-game menus.", "Mati. Ketuk untuk mengaktifkan suara klik lembut di aplikasi dan menu in-game.");
        NOTES.put("Short messages over the game and in the app, like when the second screen hides or comes back.", "Pesan singkat di atas game dan aplikasi, misalnya saat layar kedua disembunyikan atau muncul kembali.");
        NOTES.put("Top center", "Atas tengah"); NOTES.put("3 seconds", "3 detik"); NOTES.put("Up to four", "Hingga empat");
        NOTES.put("The menus' soft open sound when a pop-up comes, while Sounds is on.", "Suara lembut saat pop-up muncul (hanya jika Suara aktif).");
        NOTES.put("Cheats and mods in the quick menu", "Tab Cheats dan Mods di menu cepat");
        NOTES.put("Also offer a new version on its first day, before it is a full release", "Tawarkan juga versi baru sejak hari pertama (sebelum rilis penuh)");
        NOTES.put("Off, nothing is downloaded", "Mati, tidak ada yang diunduh");
        NOTES.put("On. A calm start and no notices over the game. Pick each part below.", "Nyala. Awal yang bersih tanpa notifikasi teknis di atas game. Atur bagiannya di bawah.");
        NOTES.put("The game's cover and a peanut instead of log lines, until the game shows.", "Cover game dan ikon kacang sebagai pengganti baris log sampai game tampil.");
        NOTES.put("No notice while the game makes graphics in the background. On a first run parts of the picture may be missing for a moment.", "Tanpa notifikasi saat grafis disiapkan di latar belakang. Pada pembukaan pertama sebagian gambar bisa tampil terlambat sesaat.");
        NOTES.put("No notice when the graphics driver left out parts of the picture.", "Tanpa notifikasi saat GPU driver melewatkan sebagian gambar.");
        NOTES.put("Off: starting a game pauses music or a video.", "Mati: membuka game akan menjeda musik atau video lain.");
        // Settings › Pengguna (2592985.jpg)
        NOTES.put("Rename", "Ubah nama"); NOTES.put("Up to 8, each with saves of their own", "Maksimal 8 pengguna, masing-masing punya save sendiri");
        NOTES.put("Who's playing?", "Siapa yang bermain?"); NOTES.put("Asks when there are two or more users", "Tanyakan saat ada dua pengguna atau lebih");
        NOTES.put("No Miis yet, shared by every user", "Belum ada Mii (dipakai bersama semua pengguna)");
        NOTES.put("Games find your amiibo on Peanuts' stand, from their next start. Off: they find none, as before.", "Game mendeteksi amiibo virtual dari pembukaan berikutnya. Mati: tidak mendeteksi amiibo.");
        NOTES.put("Turning this on downloads each amiibo's picture from AmiiboAPI on GitHub (raw.githubusercontent.com) when a page shows it. Off: Peanuts' own card, nothing downloaded.", "Jika aktif, mengunduh gambar amiibo dari AmiiboAPI di GitHub saat ditampilkan. Mati: memakai kartu bawaan tanpa mengunduh.");
        // Settings › Layar (2592984.jpg)
        NOTES.put("No TV", "Tidak ada TV"); NOTES.put("Phone", "HP");
        NOTES.put("The game has the whole screen. Companion in the in-game menu opens its companion over it.", "Game memenuhi seluruh layar. Menu Companion di dalam game membukanya di atas layar.");
        NOTES.put("Choose a screen to go to its settings.", "Pilih layar untuk membuka pengaturannya.");
        NOTES.put("Off: the game keeps the whole screen; Companion in the in-game menu opens the companion over it.", "Mati: game memakai seluruh layar; Companion dibuka lewat menu in-game.");
        NOTES.put("Off: the companion stays on this device.", "Mati: companion tetap tampil di perangkat ini.");
        NOTES.put("System: a TV or monitor shows what Android sends it. Tap to start games on the TV instead.", "Sistem: TV/monitor menampilkan output bawaan Android. Ketuk untuk menjalankan game langsung di TV.");
        NOTES.put("Landscape: the game window stays horizontal on a phone", "Lanskap: jendela game tetap mendatar di HP");
        NOTES.put("Where the game sits on this screen", "Atur posisi tampilan game di layar ini");
        NOTES.put("While Home shows a game being prepared", "Saat Home menampilkan proses prepare game");
        NOTES.put("Bottom screen, Games without a companion, Swap screens and Match main screen brightness are for a second screen built into the device. This phone has none.", "Layar bawah, Game tanpa companion, Tukar layar, dan Samakan kecerahan hanya untuk perangkat layar ganda. HP ini tidak memilikinya.");
        // Settings › Kontrol (2592982.jpg)
        NOTES.put("No controller connected. Buttons, set-up, sticks and rumble for each one", "Belum ada controller terhubung. Atur tombol, stick, dan rumble untuk tiap controller");
        NOTES.put("Layout, when it shows, size, opacity and vibration", "Tata letak, waktu tampil, ukuran, transparansi, dan getaran");
        NOTES.put("Home, or hold − and + (half a second). By touch: swipe in from the left edge, or the right edge for the quick menu, or Back", "Home, atau tahan − dan + (0,5 detik). Lewat sentuh: geser dari tepi kiri untuk menu game, tepi kanan untuk menu cepat, atau Back");
        NOTES.put("Not set: hold Home (on the AYN Thor: Back) for the quick menu", "Belum diatur: tahan Home (AYN Thor: Back) untuk membuka menu cepat");
        // Settings › Grafis (2592979.jpg)
        NOTES.put("System", "Sistem"); NOTES.put("Toast when an optimal SoC profile is applied", "Tampilkan toast saat profil SoC optimal diterapkan");
        NOTES.put("1x (the game's own)", "1x (bawaan game)");
        NOTES.put("The same look on a game's companion screen", "Tampilan yang sama di layar companion game");
        NOTES.put("Keeps the busiest threads off the small cores", "Menjauhkan thread terberat dari core kecil");
        NOTES.put("For all games. A game can have its own choice in the in-game menu", "Untuk semua game. Tiap game bisa mengatur sendiri di menu in-game");
        NOTES.put("Full", "Lengkap");
        // Settings › Library (2592977.jpg)
        NOTES.put("Games, updates and DLC, builds, saves, frontend pictures, or frontend. As many as you like.", "Game, update & DLC, build, save, gambar frontend, atau frontend. Bebas menambah sebanyak yang kamu mau.");
        NOTES.put("Game, pack and save folders", "Folder game, pack, dan save");
        NOTES.put("Reads the folders again", "Memindai ulang semua folder");
        NOTES.put("A new build starts only while the phone charges", "Build baru hanya dimulai saat HP sedang diisi daya");
        NOTES.put("Builds start from 23:00 to 7:00", "Build dimulai pukul 23:00 hingga 07:00");
        NOTES.put("No PC has connected yet", "Belum ada PC yang terhubung");
        NOTES.put("On: no .nup copy for NSP and XCI", "Nyala: tidak membuat salinan .nup untuk NSP dan XCI");
        NOTES.put("Delete original dumps of games already built", "Hapus file dump asli dari game yang sudah di-build");
        NOTES.put("Remove leftovers and old files; never saves", "Hapus file sisa dan file lama; tidak pernah menghapus save");
        // Common pop-up Sheet buttons
        NOTES.put("OK", "OK"); NOTES.put("Save", "Simpan"); NOTES.put("Apply", "Terapkan");
        NOTES.put("Delete", "Hapus"); NOTES.put("Reset", "Reset"); NOTES.put("Clear", "Bersihkan");
        NOTES.put("Yes", "Ya"); NOTES.put("No", "Tidak");

        // Settings › Developer (2593003.jpg)
        NOTES.put("Search every switch; each starts at Auto", "Cari semua switch lanjutan; semua dimulai pada Auto");
        NOTES.put("Hidden: a game with Resolution choices shows just those",
                "Disembunyikan: game yang punya pilihan Resolusi hanya menampilkan pilihan itu");
        NOTES.put("Lets adb commands add games, start Prepare and install GPU drivers. Off: only you, in the app",
                "Mengizinkan perintah adb menambah game, memulai Prepare, dan memasang GPU driver. Mati: hanya kamu di aplikasi");
        NOTES.put("Off: no messages for testers, and the in-game menu in plain words. The log keeps them. Tap to show them.",
                "Mati: tanpa pesan teknis tester dan menu in-game memakai bahasa sederhana. Log tetap mencatatnya. Ketuk untuk menampilkan.");

        // TouchPage: On-screen controller (2592999.jpg)
        NOTES.put("For all games", "Untuk semua game");
        NOTES.put("Tap the preview to edit and try the controls full screen.",
                "Ketuk pratinjau untuk mengedit dan mencoba kontrol layar penuh.");
        NOTES.put("LAYOUT", "TATA LETAK");
        NOTES.put("Edit layout", "Edit tata letak");
        NOTES.put("For all games. A game's own layout is edited on its game page or in the game.",
                "Untuk semua game. Tata letak khusus game diedit di halaman game atau saat bermain.");
        NOTES.put("Games with their own layout", "Game dengan tata letak sendiri");
        NOTES.put("Buttons shown", "Tombol yang ditampilkan");
        NOTES.put("Snap to grid", "Paskan ke grid");
        NOTES.put("A moved control lands on the grid", "Kontrol yang digeser menempel rapi ke garis grid");
        NOTES.put("Grid size", "Ukuran grid");
        NOTES.put("Editor background", "Latar editor");
        NOTES.put("The last game played", "Game terakhir dimainkan");
        NOTES.put("SHARE", "BAGIKAN");
        NOTES.put("Export layout", "Ekspor tata letak");
        NOTES.put("Import layout", "Impor tata letak");
        NOTES.put("SHOW", "TAMPILKAN");
        NOTES.put("Show", "Tampilkan");
        NOTES.put("Auto: hides when you use a controller, back when it disconnects",
                "Auto: sembunyi saat memakai controller, muncul kembali saat terputus");
        NOTES.put("Hide after no touch", "Sembunyikan jika tidak disentuh");
        NOTES.put("Show / hide button", "Tombol tampil / sembunyi");
        NOTES.put("The small button at the top centre that hides the controls",
                "Tombol kecil di tengah atas untuk menyembunyikan kontrol");
        NOTES.put("LOOK", "TAMPILAN");
        NOTES.put("Size", "Ukuran");
        NOTES.put("Opacity", "Transparansi");
        NOTES.put("Fit to screen", "Paskan ke layar");
        NOTES.put("Shrinks the controls on a short screen", "Mengecilkan kontrol di layar yang pendek");
        NOTES.put("Spacing and offset", "Jarak dan posisi");
        NOTES.put("Landscape and portrait", "Lanskap dan potret");
        NOTES.put("Colors", "Warna");
        NOTES.put("Skin", "Skin");
        NOTES.put("FEEL", "INTERAKSI");
        NOTES.put("Vibrate on press", "Getar saat ditekan");
        NOTES.put("Vibration", "Jenis getaran");
        NOTES.put("The phone's key tap (default)", "Getar tombol standar HP (default)");
        NOTES.put("Vibration strength", "Kekuatan getaran");
        NOTES.put("Touch beside the buttons", "Sentuh area di luar tombol");
        NOTES.put("Goes to the game's touch screen", "Diteruskan ke layar sentuh game");
        NOTES.put("Left stick", "Stick kiri");
        NOTES.put("Right stick", "Stick kanan");
        NOTES.put("Fixed: where it is drawn", "Tetap: mengikuti posisi yang digambar");
        NOTES.put("Invert right stick up / down", "Balik arah atas / bawah stick kanan");
        NOTES.put("Up looks down in games", "Geser atas untuk melihat ke bawah");
        NOTES.put("Invert right stick left / right", "Balik arah kiri / kanan stick kanan");
        NOTES.put("Left looks right in games", "Geser kiri untuk melihat ke kanan");
        NOTES.put("Swipe sensitivity", "Sensitivitas geser");
        NOTES.put("RESET", "RESET");
        NOTES.put("Reset the controls", "Reset kontrol");
        NOTES.put("Size, Opacity, Fit, Vibrate and Spacing back to the defaults; the layout stays",
                "Mengembalikan Ukuran, Transparansi, Fit, Getar, dan Jarak ke default; tata letak tetap aman");

        // Home / Library (2593015.jpg) & GamePage Hub (2593014.jpg)
        NOTES.put("Play", "Main");
        NOTES.put("Find", "Cari");
        NOTES.put("Sort", "Urut");
        NOTES.put("View", "Tampilan");
        NOTES.put("Build all", "Build semua");
        NOTES.put("Add cheats or mods from this device", "Tambah cheats atau mods dari perangkat ini");
        NOTES.put("Back up, restore and import", "Cadangkan, pulihkan, dan impor");
        NOTES.put("Phone's language", "Bahasa ponsel");
        NOTES.put("Rumble on, buttons as in Settings", "Getar aktif, tombol sesuai Pengaturan");
        NOTES.put("Rumble off, buttons as in Settings", "Getar mati, tombol sesuai Pengaturan");
        NOTES.put("No companion for this game yet", "Belum ada companion untuk game ini");
        NOTES.put("Built", "Sudah di-build");
        NOTES.put("Pack, folders and shortcut", "Paket, folder, dan pintasan");
        NOTES.put("Share log, title ID and folders", "Bagikan log, title ID, dan folder");
        NOTES.put("For testing. Every switch at Auto", "Untuk pengujian. Semua opsi di Auto");
        
        // UpdatePage (2593152.jpg)
        NOTES.put("You have the newest version", "Kamu sudah pakai versi terbaru");
        NOTES.put("Check again", "Cek lagi");
        NOTES.put("Checking for updates", "Memeriksa pembaruan");
        NOTES.put("Paused", "Dijeda");
        NOTES.put("Go on", "Lanjutkan");
        NOTES.put("Later", "Nanti");

        // BuildsPage (2593056.jpg)
        NOTES.put("Screens off", "Matikan layar");
        NOTES.put("Settings", "Pengaturan");
        NOTES.put("Now", "Sekarang");
        NOTES.put("History", "Riwayat");
        NOTES.put("Building, the companion installs after it", "Sedang di-build, companion dipasang setelahnya");
        NOTES.put("Importing the game", "Mengimpor game");
        NOTES.put("Converting the game's code", "Mengonversi kode game");
        NOTES.put("Finding the shaders", "Mencari shader");
        NOTES.put("Making shaders for this phone", "Membuat shader untuk perangkat ini");
        NOTES.put("Finishing up", "Menyelesaikan");
        NOTES.put("Installing the companion", "Memasang companion");
        NOTES.put("Less than a minute", "Kurang dari 1 menit");
        NOTES.put("Less than a minute left", "Kurang dari 1 menit lagi");
        NOTES.put("Pause", "Jeda");
        NOTES.put("Stop", "Hentikan");
        NOTES.put("Stop all", "Hentikan semua");

        // Add a folder Sheet (2593091.jpg)
        NOTES.put("Add a folder", "Tambah folder");
        NOTES.put("What is in the folder?", "Apa isi folder ini?");
        NOTES.put("NSP, NSZ, XCI, XCZ, .nup files and dump folders",
                "File NSP, NSZ, XCI, XCZ, .nup, dan folder dump");
        NOTES.put("Updates and DLC", "Update dan DLC");
        NOTES.put("Matched to their games by title ID", "Dicocokkan ke game lewat title ID");
        NOTES.put("Where new builds go, one folder for each game",
                "Lokasi build baru, satu folder untuk tiap game");
        NOTES.put("Where every game's save goes, for a sync app such as Syncthing",
                "Lokasi semua save game, cocok untuk sinkronisasi seperti Syncthing");
        NOTES.put("Covers and banners from ES-DE, Cocoon and the like",
                "Cover dan banner dari ES-DE, Cocoon, dan sejenisnya");
        NOTES.put("Each game ready to play gets a small file here that frontends such as Cocoon list and start.",
                "Tiap game siap main mendapat file kecil di sini agar frontend seperti Cocoon bisa menampilkannya.");
    }

    public static String text(String title, String fallback) {
        if (!I18n.isId() || title == null) return fallback;
        String tr = HELP_TEXT.get(title);
        return tr != null ? tr : fallback;
    }

    public static String deflt(String d) {
        if (!I18n.isId() || d == null) return d;
        String tr = DEFLT.get(d);
        return tr != null ? tr : d;
    }

    public static String place(SettingsSections.Section s) {
        if (s == null) return "";
        String lbl = I18n.s(s.label);
        if (!I18n.isId()) return s.key.equals("graphics") || s.key.equals("controls") ? lbl + ", for every game" : lbl;
        return s.key.equals("graphics") || s.key.equals("controls") ? lbl + ", untuk semua game" : lbl;
    }

    public static CharSequence note(CharSequence s) {
        if (!I18n.isId() || s == null) return s;
        String key = s.toString();
        String tr = NOTES.get(key);
        if (tr != null) return tr;
        String tr2 = I18n.s(key);
        return tr2 != null ? tr2 : s;
    }

    /** Translates known titles/subtitles inside any View tree when Bahasa Indonesia is active. */
    public static void translateTree(View root) {
        if (!I18n.isId() || root == null) return;
        if (root instanceof TextView) {
            TextView tv = (TextView) root;
            CharSequence c = tv.getText();
            if (c != null && c.length() > 0) {
                String orig = c.toString();
                String tr = NOTES.get(orig);
                if (tr == null) {
                    String s = I18n.s(orig);
                    if (!s.equals(orig)) tr = s;
                }
                if (tr == null) tr = dynamic(orig);
                if (tr != null && !tr.equals(orig)) tv.setText(tr);
            }
        } else if (root instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) root;
            for (int i = 0; i < g.getChildCount(); i++) translateTree(g.getChildAt(i));
        }
    }

    public static CharSequence[] translateArray(CharSequence[] items) {
        if (!I18n.isId() || items == null) return items;
        CharSequence[] out = new CharSequence[items.length];
        for (int i = 0; i < items.length; i++) out[i] = note(items[i]);
        return out;
    }

    private static String dynamic(String s) {        if (s.startsWith("What is new in ")) return "Yang baru di " + s.substring(15);
        if (s.startsWith("Default  |  /")) return "Default  |  /" + s.substring(13);
        if (s.startsWith("Active · ")) return "Aktif · " + s.substring(9);
        if (s.matches("\\d+ saves")) return s.replace(" saves", " save");
        if (s.matches("\\d+ h across \\d+ games")) return s.replace(" h across ", " jam di ").replace(" games", " game");

        if (s.matches("\\d+ game(s)?")) return s.replace(" games", " game");
        if (s.contains(" of ") && s.contains("Home and Capture are off")) {
            return s.replace(" of ", " dari ").replace(". Home and Capture are off", ". Home dan Capture dimatikan");
        }
        if (s.startsWith("The layouts for all games and each game")) {
            return "Tata letak semua game & tiap game, warna, pengaturan, dan skin sebagai file .pnc";
        }
        if (s.startsWith("A .pnc file, an ARMSX2 profile")) {
            return "File .pnc, profil/skin ARMSX2, overlay atau skin RetroArch (.zip)";
        }
        if (s.startsWith("To /")) return "Ke " + s.substring(3);
        if (s.startsWith("The save: /")) return "Lokasi save: " + s.substring(10);
        if (s.startsWith("As in Settings: ")) return "Ikuti Pengaturan: " + s.substring(16);
        if (s.startsWith("Phone's language · ")) return "Bahasa HP · " + s.substring(19).replace("not a console language, so ", "bukan bahasa konsol, memakai ");
        if (s.startsWith("Version ")) return "Versi " + s.substring(8);
        if (s.startsWith("Add a zip, a text file or a folder with cheats for ")) return "Tambahkan .zip, file .txt, atau folder berisi cheats untuk " + s.substring(51).replace("Peanuts never downloads any.", "Peanuts tidak mengunduhnya otomatis.");
        if (s.startsWith("It is beside the game file of ")) return "Ditemukan di samping file game " + s.substring(30).replace(", which does not hold it yet. Build takes it in with Import again. What did not change since the last build is kept from before, so it is much quicker than a first build. Your saves stay.", " yang belum memasukkannya. Proses build akan menggabungkannya kembali tanpa menghapus data yang tidak berubah atau save kamu.");
        if (s.startsWith("Played on ") && s.contains(", version ")) return "Diuji di " + s.substring(10).replace(", version ", ", versi ");
        if (s.contains("a build this app supports, a whole game (packed from an update dump)")) return s.replace("version ", "versi ").replace(", a build this app supports, a whole game (packed from an update dump)", ", build didukung aplikasi (game utuh dari dump update)");
        if (s.endsWith(" played")) {
            return s.replace(" h ", " j ").replace(" min", " mnt").replace(" played", " dimainkan");
        }
        if (s.contains("last ") && (s.contains(" min") || s.contains(" h"))) {
            return s.replace(" h ", " j ").replace(" min", " mnt").replace("last ", "terakhir ");
        }
        if (s.startsWith("last ")) return "terakhir " + s.substring(5);
        if (s.matches("\\d+ min")) return s.replace(" min", " mnt");
        if (s.endsWith(", Game owned")) return s.substring(0, s.length() - 12) + ", Bawaan game";
        if (s.startsWith("You have ") && s.endsWith(".")) return "Versi saat ini " + s.substring(9);
        if (s.startsWith("About ") && s.endsWith(" left")) {
            return "Sekitar " + s.substring(6, s.length() - 5)
                    .replace(" minutes", " menit").replace(" minute", " menit")
                    .replace(" hours", " jam").replace(" hour", " jam") + " lagi";
        }
        if (s.startsWith("Peanuts Native ")) return "Peanuts Mali " + s.substring(15);
        if (s.matches("STEP \\d+ OF \\d+")) {
            return s.replace("STEP ", "LANGKAH ").replace(" OF ", " DARI ");
        }
        if (s.matches("Step \\d+ of \\d+")) {
            return s.replace("Step ", "Langkah ").replace(" of ", " dari ");
        }
        if (s.matches("\\d+ game(s)? found")) {
            return s.replace(" games found", " game ditemukan").replace(" game found", " game ditemukan");
        }
        if (s.startsWith("In ") && s.contains("Anything here can be changed later in Settings.")) {
            return "Di " + s.substring(3)
                    .replace("game folders", "folder game").replace("game folder", "folder game")
                    .replace("update and DLC folders", "folder update dan DLC").replace("update and DLC folder", "folder update dan DLC")
                    .replace("with ", "dengan ")
                    .replace("Anything here can be changed later in Settings.", "Semua bisa diubah lagi nanti di Pengaturan.");
        }
        if (s.matches("All \\d+")) return "Semua " + s.substring(4);
        if (s.matches("Ready \\d+")) return "Siap " + s.substring(6);
        if (s.matches("Building \\d+")) return "Membangun " + s.substring(9);
        if (s.matches("Build needed \\d+")) return "Perlu build " + s.substring(13);
        if (s.matches("\\d+ minute(s)? ago")) return s.replace(" minutes ago", " menit lalu").replace(" minute ago", " menit lalu");
        if (s.matches("\\d+ hour(s)? ago")) return s.replace(" hours ago", " jam lalu").replace(" hour ago", " jam lalu");
        if (s.matches("\\d+ day(s)? ago")) return s.replace(" days ago", " hari lalu").replace(" day ago", " hari lalu");
        if (s.matches("All \\d+ games")) return "Semua " + s.substring(4).replace(" games", " game");
        if (s.endsWith(" once, then only what is new")) {
            return s.substring(0, s.length() - 28) + " sekali saja, lalu hanya pembaruan baru";
        }
        if (s.equals("only what is new")) return "Hanya pembaruan baru";
        if (s.matches("Updates \\d+")) return "Pembaruan " + s.substring(8);
        if (s.matches("Waiting \\d+")) return "Menunggu " + s.substring(8);
        if (s.matches("Files \\d+")) return "File " + s.substring(6);
        if (s.matches("From a file \\d+")) return "Dari file " + s.substring(12);
        if (s.startsWith("Tested on ") && s.contains(", version ")) {
            return "Diuji di " + s.substring(10).replace(", version ", ", versi ");
        }
        if (s.startsWith("Not on this device yet, ")) {
            return "Belum ada di perangkat ini, " + s.substring(24);
        }
        if (s.startsWith("Experimental on ")) {
            return "Eksperimental di " + s.substring(16).replace(", version ", ", versi ");
        }
        if (s.startsWith("Untested, version ")) {
            return "Belum diuji, versi " + s.substring(18);
        }
        if (s.startsWith("Download mod kits") && s.contains("nothing is downloaded")) {
            return "Unduh mod kits  |  Dari rilis Peanuts Mali di GitHub. Mati, tidak ada yang diunduh";
        }
        return null;
    }
}
