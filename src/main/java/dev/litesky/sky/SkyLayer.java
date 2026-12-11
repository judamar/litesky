package dev.litesky.sky;

import net.minecraft.util.ResourceLocation;

public final class SkyLayer {
	public String source;
	public Blend blend = Blend.ALPHA;
	public boolean rotate;
	/** Ticks 0-23999, or -1 when absent. */
	public int startFadeIn = -1, endFadeIn = -1, startFadeOut = -1, endFadeOut = -1;
	/** Set by SkyManager once the texture is resolved. */
	public ResourceLocation texture;
}
