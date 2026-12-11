package dev.litesky.sky;

import org.junit.Test;

import java.util.Properties;

import static org.junit.Assert.assertEquals;

public class FadeCalcTest {
	private static SkyLayer layer(String inS, String inE, String outS, String outE) {
		Properties p = new Properties();
		p.setProperty("source", "a.png");
		if (inS != null) p.setProperty("startFadeIn", inS);
		if (inE != null) p.setProperty("endFadeIn", inE);
		if (outS != null) p.setProperty("startFadeOut", outS);
		if (outE != null) p.setProperty("endFadeOut", outE);
		return SkyLayerParser.parse(p);
	}

	@Test
	public void sky1Window() {
		SkyLayer l = layer("18:00", "18:45", "18:50", "19:10");
		assertEquals(0f, FadeCalc.alpha(l, 11999), 1e-4);
		assertEquals(0.5f, FadeCalc.alpha(l, 12000 + 375), 1e-2);
		assertEquals(1f, FadeCalc.alpha(l, 12000 + 780), 1e-4);
		assertEquals(0.5f, FadeCalc.alpha(l, 12000 + 1000), 1e-2);
		assertEquals(0f, FadeCalc.alpha(l, 12000 + 1200), 1e-4);
	}

	@Test
	public void midnightWrapNoJump() {
		SkyLayer l = layer("22:00", "23:00", "4:00", "5:00");
		assertEquals(1f, FadeCalc.alpha(l, 18000 + 1000), 1e-4); // 1:00
		assertEquals(1f, FadeCalc.alpha(l, 18000), 1e-4);        // 0:00
		assertEquals(1f, FadeCalc.alpha(l, 17999), 1e-4);        // 23:59
		assertEquals(0f, FadeCalc.alpha(l, 6000 + 1), 1e-4); // 12:00 daytime
	}

	@Test
	public void noFadesAlwaysVisible() {
		SkyLayer l = layer(null, null, null, null);
		assertEquals(1f, FadeCalc.alpha(l, 0), 1e-4);
		assertEquals(1f, FadeCalc.alpha(l, 13000), 1e-4);
	}

	@Test
	public void missingStartFadeOutFadesLikeOptiFine() {
		// sky5 of the pack: in 19:30-19:50, out ends 4:40, no startFadeOut -> fade-out lasts as long as the fade-in
		SkyLayer l = layer("19:30", "19:50", null, "4:40");
		assertEquals(1f, FadeCalc.alpha(l, 21500), 1e-4);
		assertEquals(0.5f, FadeCalc.alpha(l, 22500), 2e-2);
		assertEquals(0f, FadeCalc.alpha(l, 22700), 1e-4);
	}
}
