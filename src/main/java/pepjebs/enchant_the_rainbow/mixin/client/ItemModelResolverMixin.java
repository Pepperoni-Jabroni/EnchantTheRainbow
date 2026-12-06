package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.client.GlintRendering;
import pepjebs.enchant_the_rainbow.core.GlintColors;

@Mixin(ItemModelResolver.class)
public class ItemModelResolverMixin {
    @Inject(method = "appendItemLayers", at = @At("HEAD"))
    private void enchantTheRainbow$pushColor(ItemStackRenderState state, ItemStack stack, ItemDisplayContext context,
                                             Level level, ItemOwner owner, int seed, CallbackInfo ci) {
        int color = GlintColors.id(stack);
        GlintRendering.EXTRACTING.push(color);
        if (color >= 0) {
            // keeps cached GUI item renders apart per colour
            state.appendModelIdentityElement("enchant_the_rainbow:glint_" + color);
        }
    }

    @Inject(method = "appendItemLayers", at = @At("RETURN"))
    private void enchantTheRainbow$popColor(ItemStackRenderState state, ItemStack stack, ItemDisplayContext context,
                                            Level level, ItemOwner owner, int seed, CallbackInfo ci) {
        GlintRendering.EXTRACTING.pop();
    }
}
