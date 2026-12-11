package dev.litesky;

import org.junit.Test;

import java.io.File;
import java.nio.file.Files;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class LiteSkyConfigTest {
	@Test
	public void corruptFileFallsBackToDefaults() throws Exception {
		File f = File.createTempFile("litesky", ".json");
		Files.write(f.toPath(), "{not json".getBytes("UTF-8"));
		LiteSkyConfig.enabled = false;
		LiteSkyConfig.opacity = 0.1f;
		LiteSkyConfig.load(f);
		assertTrue(LiteSkyConfig.enabled);
		assertEquals(1f, LiteSkyConfig.opacity, 1e-6);
	}

	@Test
	public void roundTrip() throws Exception {
		File f = File.createTempFile("litesky", ".json");
		LiteSkyConfig.enabled = false;
		LiteSkyConfig.opacity = 0.5f;
		LiteSkyConfig.save(f);
		LiteSkyConfig.enabled = true;
		LiteSkyConfig.opacity = 1f;
		LiteSkyConfig.load(f);
		assertFalse(LiteSkyConfig.enabled);
		assertEquals(0.5f, LiteSkyConfig.opacity, 1e-6);
	}
}
