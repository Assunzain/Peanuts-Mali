package dev.peanuts.app;

import java.util.Locale;

/**
 * Conservative compatibility gate for MaliSX2 0.7.0 (Valhall Fix).
 *
 * This only identifies GPUs explicitly covered by the upstream CSF support
 * list. It does not install or select a driver; callers must still respect
 * manual driver selections and verify the packaged driver's provenance.
 */
public final class MaliSx2Compatibility {
    private MaliSx2Compatibility() {}

    public static boolean supports(String gpuName, String socRaw, boolean armGpu) {
        if (!armGpu) return false;
        String g = gpuName == null ? "" : gpuName.toUpperCase(Locale.ROOT);
        // Explicit exclusions: newer architecture and older non-CSF generations.
        if (g.contains("G925") || g.contains("G725")
                || g.matches(".*\\bG71\\b.*") || g.matches(".*\\bG72\\b.*")) {
            return false;
        }
        if (containsAny(g, "G720", "G620", "G715", "G615", "G710", "G610", "G510", "G310")) {
            return true;
        }
        String soc = socRaw == null ? "" : socRaw.trim().toUpperCase(Locale.ROOT);
        return containsAnyExact(soc, "MT6897", "MT6899", "MT6989", "MT6896",
                "MT6895", "MT6985", "MT6983", "ZUMA", "ZUMAPRO");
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
