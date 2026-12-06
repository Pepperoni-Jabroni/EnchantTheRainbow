package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.resources.model.geometry.BakedQuad;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(ItemFeatureRenderer.class)
public class ItemFeatureRendererMixin {
    @Inject(method = "prepareMainSubmit", at = @At("HEAD"))
    private void enchantTheRainbow$begin(ItemFeatureRenderer.Submit submit, CallbackInfo ci) {
        GlintRendering.DRAWING.set(GlintRendering.submitColor(submit));
    }

    @Inject(method = "prepareMainSubmit", at = @At("RETURN"))
    private void enchantTheRainbow$end(ItemFeatureRenderer.Submit submit, CallbackInfo ci) {
        GlintRendering.DRAWING.set(-1);
    }

    @Redirect(method = "prepareMainSubmit", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;itemGlintRenderType()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$glint(BakedQuad.MaterialInfo info) {
        return GlintRendering.colored(info.itemGlintRenderType(), GlintRendering.DRAWING.get());
    }

    @Redirect(method = "prepareMainSubmit", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/resources/model/geometry/BakedQuad$MaterialInfo;itemGlintSpecialRenderType()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$glintSpecial(BakedQuad.MaterialInfo info) {
        return GlintRendering.colored(info.itemGlintSpecialRenderType(), GlintRendering.DRAWING.get());
    }
}
