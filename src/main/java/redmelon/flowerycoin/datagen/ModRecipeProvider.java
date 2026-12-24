package redmelon.flowerycoin.datagen;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Recipe;
import redmelon.flowerycoin.item.ModItems;

import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipe, BootstrapContext<Advancement> advancement) {
        return new RecipeProvider(recipe, advancement) {
            @Override
            public void buildRecipes() {
                shaped(RecipeCategory.MISC, ModItems.FLOWERY_COIN)
                        .define('G', Items.GOLD_INGOT)
                        .define('F', Items.SUNFLOWER)
                        .pattern("GGG")
                        .pattern("GFG")
                        .pattern("GGG")
                        .unlockedBy("has_sunflower", has(Items.SUNFLOWER))
                        .unlockedBy("has_gold", has(Items.GOLD_INGOT))
                        .save(this.output);
            }
        };
    }

    @Override
    public String getName() {
        return "Generated Flowery Coin";
    }
}
