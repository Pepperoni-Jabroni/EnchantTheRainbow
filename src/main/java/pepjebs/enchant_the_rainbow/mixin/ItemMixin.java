package pepjebs.enchant_the_rainbow.mixin;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.core.GlintColors;

import java.util.function.Consumer;

@Mixin(Item.class)
public class ItemMixin {

    @Inject(method = "appendHoverText", at = @At("TAIL"))
    private void enchantTheRainbow$glintColorTooltip(ItemStack stack, Item.TooltipContext context, TooltipDisplay display,
                                                     Consumer<Component> builder, TooltipFlag flag, CallbackInfo ci) {
        DyeColor color = GlintColors.get(stack);
        if (color == null) return;
        builder.accept(Component.translatable("item.enchant_the_rainbow.nether_star_fragment.color",
                Component.translatable("color.minecraft." + color.getName())).withStyle(ChatFormatting.GRAY));
    }
}
