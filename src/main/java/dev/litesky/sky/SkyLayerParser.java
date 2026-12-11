package dev.litesky.sky;

import java.util.Locale;
import java.util.Properties;

public final class SkyLayerParser {
	private SkyLayerParser() {
	}

	/** OptiFine time "hh:mm" to world ticks; 6:00 is tick 0. */
	public static int parseTime(String hhmm) {
		String[] parts = hhmm.trim().split(":");
		int h = Integer.parseInt(parts[0].trim());
		int m = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : 0;
		return Math.floorMod(h * 1000 + m * 1000 / 60 - 6000, 24000);
	}

	public static SkyLayer parse(Properties p) {
		String source = p.getProperty("source");
		if (source == null || source.trim().isEmpty()) {
			throw new IllegalArgumentException("sky layer has no source");
		}
		source = source.trim();
		if (source.startsWith("./")) {
			source = source.substring(2);
		}
		SkyLayer l = new SkyLayer();
		l.source = source;
		l.rotate = Boolean.parseBoolean(p.getProperty("rotate", "false").trim());
		try {
			l.blend = Blend.valueOf(p.getProperty("blend", "alpha").trim().toUpperCase(Locale.ROOT));
		} catch (IllegalArgumentException e) {
			l.blend = Blend.ALPHA;
		}
		l.startFadeIn = time(p, "startFadeIn");
		l.endFadeIn = time(p, "endFadeIn");
		l.startFadeOut = time(p, "startFadeOut");
		l.endFadeOut = time(p, "endFadeOut");
		return l;
	}

	private static int time(Properties p, String key) {
		String v = p.getProperty(key);
		return v == null || v.trim().isEmpty() ? -1 : parseTime(v);
	}
}
