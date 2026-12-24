package redmelon.flowerycoin.item.custom;

import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import redmelon.flowerycoin.sound.ModSounds;

import java.util.function.Consumer;

public class FloweryCoinItem extends Item {
    public FloweryCoinItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        level.playLocalSound(player, ModSounds.FLOWERY_COIN_USE, player.getSoundSource(), 1, 1 + level.getRandom().nextFloat() * 0.2F);

        return InteractionResult.SUCCESS;
    }

    @Override
    public void appendHoverText(ItemStack itemStack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag tooltipFlag) {
        builder.accept(Component.translatable("item.flowerycoin.tooltip").withColor(0xF5B027));
        super.appendHoverText(itemStack, context, display, builder, tooltipFlag);
    }
}
