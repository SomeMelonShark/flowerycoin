package redmelon.flowerycoin;

import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import redmelon.flowerycoin.item.ModItems;
import redmelon.flowerycoin.sound.ModSounds;

public class FloweryCoin implements ModInitializer {
	public static final String MOD_ID = "flowerycoin";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        ModItems.registerModItems();
        ModSounds.registerSounds();
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
