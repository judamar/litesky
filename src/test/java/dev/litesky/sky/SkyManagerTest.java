package dev.litesky.sky;

import net.minecraft.util.ResourceLocation;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class SkyManagerTest {
	private static SkyLayer layer(String name) {
		SkyLayer l = new SkyLayer();
		l.texture = new ResourceLocation("minecraft", "optifine/sky/world0/" + name);
		return l;
	}

	@Test
	public void staleAreTexturesNoLongerUsed() {
		List<SkyLayer> old = Arrays.asList(layer("a.png"), layer("b.png"), layer("a.png"));
		List<SkyLayer> fresh = Collections.singletonList(layer("b.png"));
		List<ResourceLocation> stale = SkyManager.stale(old, fresh);
		assertEquals(1, stale.size()); // duplicates collapse, still-used b.png is kept
		assertEquals("minecraft:optifine/sky/world0/a.png", stale.get(0).toString());
	}

	@Test
	public void nothingStaleWhenSameLayers() {
		List<SkyLayer> l = Arrays.asList(layer("a.png"), layer("b.png"));
		assertTrue(SkyManager.stale(l, l).isEmpty());
	}
}
