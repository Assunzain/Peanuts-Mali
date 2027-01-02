# Mortal Kombat 11 (`0100F2200C984000`)

> **3decker-NX:** profile from [nx2android](https://github.com/shirai91/nx2android) (its `nxnative/` folder, 376d4ff; by Gnaoh Neyugn, MIT), not yet tested in 3decker-NX (sin probar). Runs described below are from other apps or devices; players' reports from this app decide when this mark goes.

## Status

- Unreal Engine 3 (NetherRealm), Nintendo SDK 9.3.1, NVN.
- Builds: 1.0.26 (`v1703936`). The preparation takes these versions only.
- Reported there as **playable**. In 3decker-NX one player (Adreno 732) reached the title and no further; we have not run it.

## Patches

- 1280x1080 preview textures take the uncompressed path: the static preview textures of exactly 1280x1080 draw corrupted through the compressed path of RHICreateTexture2DFromDecompressedImage.

## From the source profile (another app)

### Game version

- Update 1.0.26 (`v1703936`) over the base game. The tested data pack also included 31 DLCs.

### Frame rate

- 60 fps in fights, and 30 fps in menus, Fatalities, and fight endings (the game's built-in caps).

### Tested devices

| Device | GPU | Vulkan driver | Game version | nx2android | Result |
|---|---|---|---|---|---|
| RedMagic 11 Pro (NX809J) | Adreno 840 | Turnip Gen8 V39 patched (Mesa 27.0.0-devel, git-2648b2059f) | 1.0.26 | `v0.4.0` | plays well: Konquer Story mode and Klassic Towers for 30 minutes; 60 fps in fights, 30 fps in menus and Fatalities/fight endings |
| Redmi Turbo 3 | Adreno 735 | - | 1.0.26 | - | playable |

Tested on RedMagic 11 Pro with PR #723 (`bbe108ab2c1c9d5fbd1e87171a852ee9abe8185b`) and PR #724 (`8bb4a4e71595f8457bd75e66c1a5e67da120af92`).

### Quirks and known issues

- Menus, Fatalities, and fight endings run at 30 fps due to the game's built-in frame-rate caps; fights run at 60 fps.

## Open

- **Flicker (report #561, Adreno 732): confirmed gone by one player** with 1.7.3, on a Turnip driver. The game writes a screen image from a compute shader, and the replay did not remake a texture that presents hold (`texture ID 559 has no view of shape 0x1 (storage): reads as unbound`, 1920x1080 RGBA8, flags 0x9). `DM_VK_IMG_UPGRADE_HELD` (on by default for this game) lets it. No other GPU has been reported.
- **Stages flicker with Background pipelines on (reports #809 and #822, one player, Adreno 732, Turnip T31v2, 1.8.0): right with them off**, so they are off by default for this game (`recommend any pso_async=off`).
  - A draw or a compute dispatch whose pipeline is not made yet is left out until it is. The game has many: a log of the same phone with them on (#561, 1.7.1) counts 22,963 draws left out by frame 2700, with one pipeline 23.7 s in the queue. That is a flicker of many seconds in each new stage, not of one frame.
  - Likely, not shown: no log of 1.8.0 on that phone with them on was sent (the one in #809 is the run with them off). Whether a stage still flickers the second time it is played is not known; if it does, something else is wrong too.
  - With them off the first visit to a stage can pause while its pipelines are made.
- **Stays on "Updating Game Data..." at the title (reports #561 and #688, the same player, 1.0.26 with 31 DLCs): cause not known.** The game goes on at 30 fps with no failed pipeline; the player left one run on for almost 6 minutes (354 s from its start).
  - It is not every run. The first one, with a new save, closed the message (`[MsgBox] Requesting close for "Updating Game Data..."`) and then asked for a web page, which the host refuses (`web::ShowWebPage (cut)`); the player stopped it there. The two later runs that reached the message had that save and did not close it. A save left half-way by the first run is a guess, not shown.
  - What the game asks for meanwhile was in the middle of the logs, which a report leaves out. From the version after 1.7.4 the log ends with `[asked]` lines (`dm/host/hle_note.c`): the calls to services the host does not have, the last one first, and the game's own last lines. A call it polls stands near the start of the list, with a high count.
  - One difference from nx2android, where the game plays: there `StandardNetworkSystemClock::GetCurrentTime` answers with the user clock, as a console that has synced once does offline; here it failed. `DM_NET_CLOCK` (on by default for this game since the version after 1.7.4) gives that answer here too. A guess, not run on a phone: `network clock` in the `[asked]` lines tells whether this game asks at all; with no such line the switch does nothing and the cause is another one.
  - Next checks: a log from the next version, and one run with a new save (the old one kept aside).

  - **Since 1.8.0 the same player gets past it, to menus and fights** (#809). The log has `network clock 19729` in its `[asked]` line, so the game does poll that clock. The guess fits; the switch was not tried off again.

- A first run in 3decker-NX: start, menus, play, a save, and the frame rate.
- The translator reads `LDC.U16 c[14][0x8448]` (a constant buffer load with no base register and an offset of 0x8000 or more) with a signed offset; nx2android's translator takes it as unsigned and clamps loads past the bank. Until the translator here does too, the shaders with such loads can read wrong values.
- Storage image use of display and colour textures without the NVN image flag, storage writes from graphics shaders and samplers whose texture and sampler words come from two uniform buffers needed switches there. The display textures: see the flicker above. The other two are not checked.
- The movies hand over a native texture with a capacity of 0; `hle_movie.c` takes that since this import.
- The game's `.xxx` packages are Oodle-compressed: the preparation decodes them on the phone, and 76,865 shaders make it long.

## Peanuts Mali Verified Notes (Dimensity 7300 / Mali-G615 MC2)

- **Recommended driver:** `PanVK_faux123_universal_v2.1.0-beta-19` (clean rendering, `~400-500 MiB` image memory, `23.9-25.5` active median FPS, `31.4-33.0` peak FPS, `GPU busy p50 ~31.7-32.6 ms`).
- **Automatic defaults enabled in `game.tsv`:**
  - `baseline 2` (`DM_VK_IMG_DEAD=1`, prevents LMK/OOM growth from superseded GPU-written images).
  - `mem_fileback off` (`DM_MEM_FILEBACK=0`) and `pool_giveback sync` (`DM_VK_GIVEBACK_ASYNC=0`): verified on `peanuts-mali-1.0.3` with `PanVK_faux123_universal_v2.1.0-beta-19` (`8,264` frames, `6` `LoadMap` transitions, `0` crashes, cumulative give-back GPU wait dropped from `10,786 ms` to `537 ms`). Previously `pool_giveback async` + `DM_MEM_FILEBACK=1` hit a `SerializeExportsThread` `SIGSEGV` (`main+0x36fa44`) during `LoadMap: BGND_MainMenuBackground`.
  - `option.DM_VK_IMG_UPGRADE_HELD=on`, `pso_async=off`, `option.DM_NET_CLOCK=on`.
- **Mali/PanVK engine default (`vka_dstate.c`):** `DM_VK_MALI_DRV_STAMP_GUARD` defaults to `1` on PanVK and Arm proprietary Mali drivers (raises `DM_VK_DRV_STAMP` reuse from `0%` to `100%` of rebinds and lowers push-descriptor time).
- **Avoid on MK11:**
  - `DM_VK_DEFER_FREE=1` worsened pool-placement/fence stalls on 7.3 GiB RAM (`38.4 s` transition spike); leave it at `0`.
  - `DM_VK_MALI_BC_GPU=1` with `DM_VK_IMG_GPU_ONCE=0` pins GPU-decoded BC textures on `malisx2` (`5,834` images / `1,040 MiB`) and triggers Android OOM.
  - `DM_VK_NDSR_SHARP=0.0` sets FSR 1 RCAS sharpness to **maximum** (in stops, `0.25` is AMD's default; `< 0` such as `-1` disables RCAS). It only applies to FSR 1 (`DM_VK_NDSR=2`), not SGSR 1 (`DM_VK_NDSR=4`).
- **Known driver/game limits:** `malisx2 0.8.1` runs fast (`25.8` active median / `31.5` peak FPS at `0.75x`) but shows random colored pixel dashes on dark menus on Mali-G615 (see `bmdhacks/malisx2#121`). Brief jagged edges during fast motion or taunts are caused by MK11's dynamic resolution (`1024x576` / `864x488`) + TAA disocclusion.
