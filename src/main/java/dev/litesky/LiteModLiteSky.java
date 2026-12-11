package dev.litesky;

import com.mumfrey.liteloader.LiteMod;

import java.io.File;

public class LiteModLiteSky implements LiteMod {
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
	}

	@Override
	public void upgradeSettings(String version, File configPath, File oldConfigPath) {
	}
}
