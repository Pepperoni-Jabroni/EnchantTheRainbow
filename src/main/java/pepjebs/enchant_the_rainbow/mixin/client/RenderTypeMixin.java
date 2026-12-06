package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.rendertype.PreparedRenderType;
import net.minecraft.client.renderer.rendertype.RenderType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(RenderType.class)
public class RenderTypeMixin implements GlintRendering.ColoredRenderType {
    @Unique
    private int enchantTheRainbow$glintColor = -1;

    @Override
    public int enchantTheRainbow$getGlintColor() { return enchantTheRainbow$glintColor; }

    @Override
    public void enchantTheRainbow$setGlintColor(int color) { enchantTheRainbow$glintColor = color; }

    @Inject(method = "prepare", at = @At("HEAD"))
    private void enchantTheRainbow$beginPrepare(CallbackInfoReturnable<PreparedRenderType> cir) {
        GlintRendering.PREPARING.set(enchantTheRainbow$glintColor);
    }

    @Inject(method = "prepare", at = @At("RETURN"))
    private void enchantTheRainbow$endPrepare(CallbackInfoReturnable<PreparedRenderType> cir) {
        GlintRendering.PREPARING.set(-1);
    }
}
