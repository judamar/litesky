package dev.litesky.sky;

import dev.litesky.LiteSkyConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.multiplayer.WorldClient;
import org.lwjgl.opengl.GL11;

import java.util.List;

public final class SkyRenderer {
	private SkyRenderer() {
	}

	public static void render(WorldClient world, float partialTicks) {
		List<SkyLayer> layers = SkyManager.INSTANCE.layers();
		if (!LiteSkyConfig.enabled || layers.isEmpty() || world.provider.getDimensionType().getId() != 0) {
			return;
		}
		float weather = (1f - world.getRainStrength(partialTicks)) * LiteSkyConfig.opacity;
		long time = world.getWorldTime();
		Minecraft mc = Minecraft.getMinecraft();

		GlStateManager.disableAlpha();
		GlStateManager.disableFog();
		GlStateManager.disableLighting();
		GlStateManager.depthMask(false);
		GlStateManager.enableTexture2D();
		GlStateManager.enableBlend();

		for (SkyLayer l : layers) {
			float a = FadeCalc.alpha(l, time) * weather;
			if (a <= 0.001f) {
				continue;
			}
			mc.getTextureManager().bindTexture(l.texture);
			applyBlend(l.blend, a);
			GlStateManager.pushMatrix();
			if (l.rotate) {
				GlStateManager.rotate(-90f, 0f, 1f, 0f);
				GlStateManager.rotate(world.getCelestialAngle(partialTicks) * 360f, 1f, 0f, 0f);
			}
			drawCube();
			GlStateManager.popMatrix();
		}

		GlStateManager.tryBlendFuncSeparate(GL11.GL_SRC_ALPHA, GL11.GL_ONE_MINUS_SRC_ALPHA, GL11.GL_ONE, GL11.GL_ZERO);
		GlStateManager.color(1f, 1f, 1f, 1f);
		GlStateManager.disableBlend();
		GlStateManager.enableAlpha();
		GlStateManager.depthMask(true);
	}

	private static void applyBlend(Blend b, float a) {
		if (b == Blend.REPLACE) {
			GlStateManager.disableBlend();
			GlStateManager.color(1f, 1f, 1f, 1f);
			return;
		}
		GlStateManager.enableBlend();
		int src, dst;
		boolean alphaColor = true;
		switch (b) {
			case ADD:
				src = GL11.GL_SRC_ALPHA; dst = GL11.GL_ONE; break;
			case SUBTRACT:
				src = GL11.GL_ONE_MINUS_DST_COLOR; dst = GL11.GL_ZERO; alphaColor = false; break;
			case MULTIPLY:
				src = GL11.GL_DST_COLOR; dst = GL11.GL_ZERO; alphaColor = false; break;
			case DODGE:
				src = GL11.GL_ONE; dst = GL11.GL_ONE; alphaColor = false; break;
			case BURN:
				src = GL11.GL_ZERO; dst = GL11.GL_ONE_MINUS_SRC_COLOR; alphaColor = false; break;
			case SCREEN:
				src = GL11.GL_ONE; dst = GL11.GL_ONE_MINUS_SRC_COLOR; alphaColor = false; break;
			case OVERLAY:
				src = GL11.GL_DST_COLOR; dst = GL11.GL_SRC_COLOR; alphaColor = false; break;
			default:
				src = GL11.GL_SRC_ALPHA; dst = GL11.GL_ONE_MINUS_SRC_ALPHA; break;
		}
		GlStateManager.tryBlendFuncSeparate(src, dst, GL11.GL_ONE, GL11.GL_ZERO);
		if (alphaColor) {
			GlStateManager.color(1f, 1f, 1f, a);
		} else {
			GlStateManager.color(a, a, a, 1f);
		}
	}

	/** Six faces, each a cell of the 3x2 atlas, oriented like the vanilla End sky box. */
	private static void drawCube() {
		Tessellator t = Tessellator.getInstance();
		BufferBuilder buf = t.getBuffer();
		for (int i = 0; i < 6; i++) {
			GlStateManager.pushMatrix();
			if (i == 1) GlStateManager.rotate(90f, 1f, 0f, 0f);
			if (i == 2) GlStateManager.rotate(-90f, 1f, 0f, 0f);
			if (i == 3) GlStateManager.rotate(180f, 1f, 0f, 0f);
			if (i == 4) GlStateManager.rotate(90f, 0f, 0f, 1f);
			if (i == 5) GlStateManager.rotate(-90f, 0f, 0f, 1f);
			double u0 = (i % 3) / 3.0, u1 = u0 + 1.0 / 3.0, v0 = (i / 3) / 2.0, v1 = v0 + 0.5;
			buf.begin(GL11.GL_QUADS, DefaultVertexFormats.POSITION_TEX);
			buf.pos(-100, -100, -100).tex(u0, v0).endVertex();
			buf.pos(-100, -100, 100).tex(u0, v1).endVertex();
			buf.pos(100, -100, 100).tex(u1, v1).endVertex();
			buf.pos(100, -100, -100).tex(u1, v0).endVertex();
			t.draw();
			GlStateManager.popMatrix();
		}
	}
}
