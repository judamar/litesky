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
		LiteSkyConfig.rotY = 90;
		LiteSkyConfig.save(f);
		LiteSkyConfig.enabled = true;
		LiteSkyConfig.opacity = 1f;
		LiteSkyConfig.rotY = 0;
		LiteSkyConfig.load(f);
		assertEquals(90, LiteSkyConfig.rotY);
		assertFalse(LiteSkyConfig.enabled);
		assertEquals(0.5f, LiteSkyConfig.opacity, 1e-6);
	}

	@Test
	public void rotationAppliesOnlyToConfiguredSources() {
		LiteSkyConfig.rotatedSources = new String[]{"starfield", "cloud1"};
		assertTrue(LiteSkyConfig.isRotated("starfield03.png"));
		assertTrue(LiteSkyConfig.isRotated("Cloud1.png"));
		assertFalse(LiteSkyConfig.isRotated("sky_sunflare.png"));
		assertFalse(LiteSkyConfig.isRotated("cloud2.png"));
	}

	@Test
	public void outOfRangeRotationIsNormalized() throws Exception {
		File f = File.createTempFile("litesky", ".json");
		Files.write(f.toPath(), "{\"rotX\":-90,\"rotZ\":725}".getBytes("UTF-8"));
		LiteSkyConfig.load(f);
		assertEquals(270, LiteSkyConfig.rotX);
		assertEquals(5, LiteSkyConfig.rotZ);
	}
}
