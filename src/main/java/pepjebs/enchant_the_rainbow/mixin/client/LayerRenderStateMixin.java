package pepjebs.enchant_the_rainbow.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(ItemStackRenderState.LayerRenderState.class)
public class LayerRenderStateMixin {
    @Unique
    private int enchantTheRainbow$glintColor = -1;

    @Inject(method = "clear", at = @At("TAIL"))
    private void enchantTheRainbow$clear(CallbackInfo ci) {
        enchantTheRainbow$glintColor = -1;
    }

    @Inject(method = "setFoilType", at = @At("TAIL"))
    private void enchantTheRainbow$captureColor(ItemStackRenderState.FoilType foilType, CallbackInfo ci) {
        enchantTheRainbow$glintColor = foilType == ItemStackRenderState.FoilType.NONE ? -1 : GlintRendering.EXTRACTING.peek();
    }

    @Inject(method = "submit", at = @At("HEAD"))
    private void enchantTheRainbow$beginSubmit(PoseStack poseStack, SubmitNodeCollector collector,
                                               int light, int overlay, int outline, CallbackInfo ci) {
        GlintRendering.SUBMITTING.push(enchantTheRainbow$glintColor);
    }

    @Inject(method = "submit", at = @At("RETURN"))
    private void enchantTheRainbow$endSubmit(PoseStack poseStack, SubmitNodeCollector collector,
                                             int light, int overlay, int outline, CallbackInfo ci) {
        GlintRendering.SUBMITTING.pop();
    }
}
