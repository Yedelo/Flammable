package at.yedel.flammable;


import at.yedel.flammable.config.FlammableConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import net.fabricmc.api.ModInitializer;



// Firecraft
public class Flammable implements ModInitializer {
	public static final Logger flamelog = LoggerFactory.getLogger("Flammable");

	private void initialize() {
		FlammableConfig.initialize();
		flamelog.info("Flammable!");
	}

	@Override
	public void onInitialize() {
		initialize();
	}
}