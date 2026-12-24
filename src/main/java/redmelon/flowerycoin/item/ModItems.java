package redmelon.flowerycoin.item;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import redmelon.flowerycoin.FloweryCoin;
import redmelon.flowerycoin.item.custom.FloweryCoinItem;

import java.util.function.Function;

public class ModItems {
    public static final Item FLOWERY_COIN = registerItem("flowery_coin", FloweryCoinItem::new);

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        return Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(FloweryCoin.MOD_ID, name),
                function.apply(new Item.Properties().setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(FloweryCoin.MOD_ID, name)))));
    }

    public static void registerModItems() {
        FloweryCoin.LOGGER.info("Registering Mod Items for " + FloweryCoin.MOD_ID);

        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.INGREDIENTS).register((output) -> {
            output.accept(FLOWERY_COIN);
        });
    }
}
