package dev.litesky.mixins;

import dev.litesky.gui.LiteSkyOptionsPage;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

// LiteOptimizer's own classes are not obfuscated, hence remap = false; the constructor is matched by name only.
@Mixin(targets = "me.jellysquid.mods.sodium.client.gui.SodiumOptionsGUI", remap = false)
public abstract class MixinSodiumOptionsGUI {
	@Shadow
	private List<OptionPage> pages;

	@Inject(method = "<init>", at = @At("RETURN"), remap = false)
	private void litesky$addPage(CallbackInfo ci) {
		this.pages.add(LiteSkyOptionsPage.create());
	}
}
