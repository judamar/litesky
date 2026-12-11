package dev.litesky.sky;

import net.minecraft.client.resources.IResource;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.util.ResourceLocation;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Properties;

public class SkyManager implements IResourceManagerReloadListener {
	public static final SkyManager INSTANCE = new SkyManager();
	private static final Logger LOG = LogManager.getLogger("LiteSky");
	private static final String DIR = "optifine/sky/world0/";

	private volatile List<SkyLayer> layers = Collections.emptyList();

	public List<SkyLayer> layers() {
		return layers;
	}

	@Override
	public void onResourceManagerReload(IResourceManager rm) {
		reload(rm);
	}

	public void reload(IResourceManager rm) {
		List<SkyLayer> out = new ArrayList<>();
		// OptiFine numbering is consecutive: the first missing skyN.properties ends the list.
		for (int n = 1; ; n++) {
			ResourceLocation props = new ResourceLocation("minecraft", DIR + "sky" + n + ".properties");
			Properties p = new Properties();
			try (IResource r = rm.getResource(props); InputStream in = r.getInputStream()) {
				p.load(in);
			} catch (IOException e) {
				break;
			}
			try {
				SkyLayer l = SkyLayerParser.parse(p);
				ResourceLocation tex = new ResourceLocation("minecraft", DIR + l.source);
				rm.getResource(tex).close();
				l.texture = tex;
				out.add(l);
			} catch (IOException | RuntimeException e) {
				LOG.warn("Skipping sky layer {} ({}): {}", n, props, e.toString());
			}
		}
		layers = Collections.unmodifiableList(out);
		LOG.info("Loaded {} sky layers", out.size());
	}
}
