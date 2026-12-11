package dev.litesky.gui;

import com.google.common.collect.ImmutableList;
import dev.litesky.LiteModLiteSky;
import dev.litesky.LiteSkyConfig;
import me.jellysquid.mods.sodium.client.gui.options.OptionGroup;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpact;
import me.jellysquid.mods.sodium.client.gui.options.OptionImpl;
import me.jellysquid.mods.sodium.client.gui.options.OptionPage;
import me.jellysquid.mods.sodium.client.gui.options.control.ControlValueFormatter;
import me.jellysquid.mods.sodium.client.gui.options.control.SliderControl;
import me.jellysquid.mods.sodium.client.gui.options.control.TickBoxControl;
import me.jellysquid.mods.sodium.client.gui.options.storage.OptionStorage;
import net.minecraft.util.text.TextComponentTranslation;

import java.util.function.BiConsumer;
import java.util.function.Function;

public final class LiteSkyOptionsPage {
	private static final OptionStorage<Void> STORAGE = new OptionStorage<Void>() {
		@Override
		public Void getData() {
			return null;
		}

		@Override
		public void save() {
			LiteSkyConfig.save(LiteModLiteSky.configFile);
		}
	};

	private LiteSkyOptionsPage() {
	}

	public static OptionPage create() {
		OptionGroup general = OptionGroup.createBuilder()
				.add(OptionImpl.createBuilder(boolean.class, STORAGE)
						.setName(new TextComponentTranslation("litesky.options.enabled.name"))
						.setTooltip(new TextComponentTranslation("litesky.options.enabled.tooltip"))
						.setControl(TickBoxControl::new)
						.setImpact(OptionImpact.LOW)
						.setBinding((u, v) -> LiteSkyConfig.enabled = v, u -> LiteSkyConfig.enabled)
						.build())
				.add(slider("opacity", 0, 100, 5, ControlValueFormatter.percentage(),
						(u, v) -> LiteSkyConfig.opacity = v / 100f, u -> Math.round(LiteSkyConfig.opacity * 100)))
				.build();

		OptionGroup rotation = OptionGroup.createBuilder()
				.add(slider("rot_x", 0, 355, 5, deg(), (u, v) -> LiteSkyConfig.rotX = v, u -> LiteSkyConfig.rotX))
				.add(slider("rot_y", 0, 355, 5, deg(), (u, v) -> LiteSkyConfig.rotY = v, u -> LiteSkyConfig.rotY))
				.add(slider("rot_z", 0, 355, 5, deg(), (u, v) -> LiteSkyConfig.rotZ = v, u -> LiteSkyConfig.rotZ))
				.build();

		return new OptionPage(new TextComponentTranslation("litesky.options.page"), ImmutableList.of(general, rotation));
	}

	private static ControlValueFormatter deg() {
		return v -> v + "°";
	}

	private static OptionImpl<Void, Integer> slider(String key, int min, int max, int step, ControlValueFormatter f,
													BiConsumer<Void, Integer> set, Function<Void, Integer> get) {
		return OptionImpl.createBuilder(int.class, STORAGE)
				.setName(new TextComponentTranslation("litesky.options." + key + ".name"))
				.setTooltip(new TextComponentTranslation("litesky.options." + key + ".tooltip"))
				.setControl(opt -> new SliderControl(opt, min, max, step, f))
				.setImpact(OptionImpact.LOW)
				.setBinding(set, get)
				.build();
	}
}
