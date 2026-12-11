package dev.litesky.sky;

import org.junit.Test;

import java.io.InputStream;
import java.util.Properties;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SkyLayerParserTest {
	private static Properties load(String name) throws Exception {
		Properties p = new Properties();
		try (InputStream in = SkyLayerParserTest.class.getResourceAsStream("/" + name)) {
			p.load(in);
		}
		return p;
	}

	@Test
	public void parseTime() {
		assertEquals(0, SkyLayerParser.parseTime("6:00"));
		assertEquals(12000, SkyLayerParser.parseTime("18:00"));
		assertEquals(18000, SkyLayerParser.parseTime("0:00"));
		assertEquals(12000 + 750, SkyLayerParser.parseTime("18:45"));
	}

	@Test
	public void parsesRealSky1() throws Exception {
		SkyLayer l = SkyLayerParser.parse(load("sky1.properties"));
		assertEquals("cloud2.png", l.source);
		assertEquals(Blend.ADD, l.blend);
		assertTrue(l.rotate);
		assertEquals(12000, l.startFadeIn);
		assertEquals(12750, l.endFadeIn);
		assertEquals(12833, l.startFadeOut);
		assertEquals(13166, l.endFadeOut);
	}

	@Test
	public void parsesRealSky3Screen() throws Exception {
		SkyLayer l = SkyLayerParser.parse(load("sky3.properties"));
		assertEquals("cloud1.png", l.source);
		assertEquals(Blend.SCREEN, l.blend);
	}

	@Test
	public void missingStartFadeOutIsMinusOne() {
		Properties p = new Properties();
		p.setProperty("source", "a.png");
		p.setProperty("startFadeIn", "6:00");
		assertEquals(-1, SkyLayerParser.parse(p).startFadeOut);
	}

	@Test(expected = IllegalArgumentException.class)
	public void missingSourceThrows() {
		SkyLayerParser.parse(new Properties());
	}

	@Test
	public void burnBlendParses() {
		Properties p = new Properties();
		p.setProperty("source", "a.png");
		p.setProperty("blend", "burn");
		assertEquals(Blend.BURN, SkyLayerParser.parse(p).blend);
	}

	@Test
	public void unknownBlendIsAlpha() {
		Properties p = new Properties();
		p.setProperty("source", "a.png");
		p.setProperty("blend", "foo");
		assertEquals(Blend.ALPHA, SkyLayerParser.parse(p).blend);
	}
}
