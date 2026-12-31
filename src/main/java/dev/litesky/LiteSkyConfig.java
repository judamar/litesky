package dev.litesky;

import com.google.gson.Gson;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

public class LiteSkyConfig {
	public static boolean enabled = true;
	/** 0..1, multiplies every layer's alpha. */
	public static float opacity = 1f;
	/** Extra rotation in degrees (0-355) applied to the rotating sky layers, so a bright spot need not sit on the rotation axis. */
	public static int rotX, rotY, rotZ;
	/** Layers whose source file name contains one of these (case-insensitive) keep their position: every other layer gets the extra rotation. */
	public static String[] fixedSources = {"sunflare"};

	private static final Gson GSON = new Gson();

	private static class Data {
		boolean enabled = true;
		float opacity = 1f;
		int rotX, rotY, rotZ;
		String[] fixedSources = {"sunflare"};
	}

	public static void load(File f) {
		Data d = new Data();
		try {
			Data read = GSON.fromJson(new String(Files.readAllBytes(f.toPath()), StandardCharsets.UTF_8), Data.class);
			if (read != null) {
				d = read;
			}
		} catch (IOException | RuntimeException e) {
			// shortcut: a missing or corrupt file silently means defaults; add a log line if users report lost settings
		}
		enabled = d.enabled;
		opacity = Math.max(0f, Math.min(1f, d.opacity));
		rotX = Math.floorMod(d.rotX, 360);
		rotY = Math.floorMod(d.rotY, 360);
		rotZ = Math.floorMod(d.rotZ, 360);
		fixedSources = d.fixedSources == null ? new String[0] : d.fixedSources;
	}

	public static void save(File f) {
		Data d = new Data();
		d.enabled = enabled;
		d.opacity = opacity;
		d.rotX = rotX;
		d.rotY = rotY;
		d.rotZ = rotZ;
		d.fixedSources = fixedSources;
		try {
			Files.write(f.toPath(), GSON.toJson(d).getBytes(StandardCharsets.UTF_8));
		} catch (IOException e) {
			// config is non-critical; keep running with the in-memory values
		}
	}

	public static boolean isRotated(String source) {
		String lower = source.toLowerCase(java.util.Locale.ROOT);
		for (String k : fixedSources) {
			if (k != null && !k.isEmpty() && lower.contains(k.toLowerCase(java.util.Locale.ROOT))) {
				return false;
			}
		}
		return true;
	}
}
