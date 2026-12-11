package dev.litesky;

import com.mumfrey.liteloader.LiteMod;

import dev.litesky.sky.SkyManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.IReloadableResourceManager;

import java.io.File;

public class LiteModLiteSky implements LiteMod {
	public static File configFile;

	@Override
	public String getName() {
		return "LiteSky";
	}

	@Override
	public String getVersion() {
		return "1.0.0";
	}

	@Override
	public void init(File configPath) {
		configFile = new File(configPath, "litesky.json");
		LiteSkyConfig.load(configFile);
		((IReloadableResourceManager) Minecraft.getMinecraft().getResourceManager()).registerReloadListener(SkyManager.INSTANCE);
	}

	@Override
	public void upgradeSettings(String version, File configPath, File oldConfigPath) {
	}
}
