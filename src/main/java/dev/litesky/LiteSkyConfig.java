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

	private static final Gson GSON = new Gson();

	private static class Data {
		boolean enabled = true;
		float opacity = 1f;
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
	}

	public static void save(File f) {
		Data d = new Data();
		d.enabled = enabled;
		d.opacity = opacity;
		try {
			Files.write(f.toPath(), GSON.toJson(d).getBytes(StandardCharsets.UTF_8));
		} catch (IOException e) {
			// config is non-critical; keep running with the in-memory values
		}
	}
}
