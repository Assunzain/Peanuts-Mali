package dev.peanuts.app;

import java.util.Locale;

/**
 * Compatibility gate for MaliSX2 0.7.0 (Valhall Fix).
 *
 * Prefer the detected GPU model. SoC fallback is used only when the GPU model
 * is unavailable; a conflicting SoC string must never override a known GPU.
 */
public final class MaliSx2Compatibility {
    private MaliSx2Compatibility() {}

    public static boolean supports(String gpuName, String socRaw, boolean armGpu) {
        if (!armGpu) return false;
        String g = gpuName == null ? "" : gpuName.trim().toUpperCase(Locale.ROOT);
        if (!g.isEmpty()) {
            if (isExcluded(g)) return false;
            return containsAny(g, "G720", "G620", "G715", "G615",
                    "G710", "G610", "G510", "G310");
        }

        // SoC fallback is deliberately narrow and only used when GPU detection failed.
        String soc = socRaw == null ? "" : socRaw.trim().toUpperCase(Locale.ROOT);
        return containsAnyExact(soc, "MT6897", "MT6899", "MT6989", "MT6896",
                "MT6895", "MT6985", "MT6983", "ZUMA", "ZUMAPRO");
    }

    private static boolean isExcluded(String gpu) {
        return containsAny(gpu, "G925", "G725")
                || gpu.matches(".*\\bG71\\b.*")
                || gpu.matches(".*\\bG72\\b.*");
    }

    private static boolean containsAny(String value, String... tokens) {
        for (String token : tokens) if (value.contains(token)) return true;
        return false;
    }

    private static boolean containsAnyExact(String value, String... tokens) {
        for (String token : tokens) if (value.equals(token)) return true;
        return false;
    }
}
