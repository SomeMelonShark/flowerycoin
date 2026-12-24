package redmelon.flowerycoin.sound;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import redmelon.flowerycoin.FloweryCoin;

public class ModSounds {
    public static final SoundEvent FLOWERY_COIN_USE = registerSoundEvent("flowery_coin_use");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.fromNamespaceAndPath(FloweryCoin.MOD_ID, name);
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }

    public static void registerSounds() {
        FloweryCoin.LOGGER.info("Registering my Jasounds for " + FloweryCoin.MOD_ID);
    }
}
