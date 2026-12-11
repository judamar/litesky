package dev.litesky.sky;

public final class FadeCalc {
	private static final int DAY = 24000;

	private FadeCalc() {
	}

	/**
	 * Opacity 0..1 for a layer. The cycle is anchored on startFadeIn so a window crossing
	 * midnight uses the same math. Without a fade-in window the layer is always visible.
	 */
	public static float alpha(SkyLayer l, long worldTime) {
		if (l.startFadeIn < 0) {
			return 1f;
		}
		int endIn = l.endFadeIn < 0 ? l.startFadeIn : l.endFadeIn;
		int t = rel((int) (worldTime % DAY), l.startFadeIn);
		int inDur = rel(endIn, l.startFadeIn);
		if (t < inDur) {
			return t / (float) inDur;
		}
		if (l.endFadeOut < 0) {
			return 1f;
		}
		int outEnd = rel(l.endFadeOut, l.startFadeIn);
		int outStart;
		if (l.startFadeOut >= 0) {
			outStart = rel(l.startFadeOut, l.startFadeIn);
		} else {
			// OptiFine default: the fade-out lasts as long as the fade-in, and starts at least one fade-in after it ended
			outStart = Math.min(outEnd, Math.max(2 * inDur, outEnd - inDur));
		}
		if (t >= outEnd) {
			return 0f;
		}
		if (t >= outStart) {
			return 1f - (t - outStart) / (float) (outEnd - outStart);
		}
		return 1f;
	}

	private static int rel(int tick, int anchor) {
		return Math.floorMod(tick - anchor, DAY);
	}
}
