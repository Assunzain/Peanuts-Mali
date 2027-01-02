                w -> GameUpscaler.sharpDefault(this, GameUpscaler.SHARPS[w]))).chevron(this);
        perf.addView(sharpRow.view);
        Ui.Setting crt = new Ui.Setting(this, "📼", "CRT filter", null).chevron(this);   // the default for every game (CrtFilter)
        crt.view.setOnClickListener(v -> new dev.peanuts.ui.Sheet(this).setTitle("CRT filter")
                .setSingleChoiceItems(CrtFilter.MODES, CrtFilter.mode(this), (d, w) -> { CrtFilter.modeDefault(this, w); crt.value(CrtFilter.label(w)); d.dismiss(); })
                .setNegativeButton("Cancel", null).show());
        crt.value(CrtFilter.label(CrtFilter.mode(this)));
        perf.addView(crt.view);
        Ui.Setting fxaa = new Ui.Setting(this, "✨", "FXAA anti-aliasing", null).chevron(this);   // the default for every game (FxaaFilter)
        fxaa.view.setOnClickListener(v -> {
            String[] opts = dev.peanuts.ui.I18n.isId() ? new String[]{"Mati", "Kecil (halus ringan)", "Sedang (seimbang)", "Besar (halus kuat)"} : FxaaFilter.MODES;
            String title = dev.peanuts.ui.I18n.isId() ? "Anti-aliasing FXAA" : "FXAA anti-aliasing";
            String cancel = dev.peanuts.ui.I18n.isId() ? "Batal" : "Cancel";
            new dev.peanuts.ui.Sheet(this).setTitle(title)
                    .setSingleChoiceItems(opts, FxaaFilter.mode(this), (d, w) -> { FxaaFilter.modeDefault(this, w); fxaa.value(FxaaFilter.label(w)); d.dismiss(); })
                    .setNegativeButton(cancel, null).show();
        });
        fxaa.value(FxaaFilter.label(FxaaFilter.mode(this)));
        perf.addView(fxaa.view);
        if (dev.peanuts.companion.CompanionCrt.supported())   // the CRT filter on the companion's page too (dev.peanuts.companion.CompanionCrt; Android 13 and later)
            perf.addView(new Ui.Setting(this, "🖥️", "CRT filter on the bottom screen", null).toggle(this, CrtFilter.bottom(this), (b, on) -> CrtFilter.bottom(this, on))
                    .value("The same look on a game's companion screen").view);
        drsRow = new Ui.Setting(this, "📐", "Dynamic resolution", v -> DrsSlider.dialog(this, "", Prefs.drs(this), null, true, w -> Prefs.drsDefault(this, w),
                this::refreshSettings)).chevron(this);
        perf.addView(drsRow.view);
        if (!Profile.anyDrs()) drsRow.view.setVisibility(View.GONE);   // as Resolution's: no game with drs_ctl rows, so the default would do nothing (GitHub #3484)
        // Frame generation as the Upscaler: the generator picked from a list (Off, ZeroFG, LSFG), and its options in a row of their own while one is chosen
        lsfgRow = new Ui.Setting(this, "✨", "Frame generation", v -> {
            if (!BuildConfig.NX_LSFG) { frameGen(); return; }
            int[] o = FrameGenChoice.offered(BuildConfig.NX_ZEROFG);