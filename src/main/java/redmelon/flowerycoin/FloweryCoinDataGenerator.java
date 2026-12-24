package redmelon.flowerycoin;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;
import redmelon.flowerycoin.datagen.ModModelProvider;
import redmelon.flowerycoin.datagen.ModRecipeProvider;
import redmelon.flowerycoin.datagen.ModSoundsProvider;

public class FloweryCoinDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
        var pack = fabricDataGenerator.createPack();

        pack.addProvider(ModModelProvider::new);
        pack.addProvider(ModRecipeProvider::new);
        pack.addProvider(ModSoundsProvider::new);
	}
}
