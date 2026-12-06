package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(ItemFeatureRenderer.Submit.class)
public class ItemFeatureRendererSubmitMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void enchantTheRainbow$tagColor(CallbackInfo ci) {
        GlintRendering.tagSubmit(this);
    }
}
