package dev.litesky.mixins;

import dev.litesky.sky.SkyRenderer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderGlobal;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Own priority so ordering vs LiteOptimizer's RenderGlobal mixins never matters (they hook renderEntities only).
@Mixin(value = RenderGlobal.class, priority = 1100)
public class MixinRenderGlobal {
	@Inject(method = "renderSky(FI)V", at = @At("RETURN"))
	private void litesky$renderSky(float partialTicks, int pass, CallbackInfo ci) {
		Minecraft mc = Minecraft.getMinecraft();
		if (mc.world != null) {
			SkyRenderer.render(mc.world, partialTicks);
		}
	}
}
