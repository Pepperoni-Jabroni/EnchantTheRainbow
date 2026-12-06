package pepjebs.enchant_the_rainbow.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.ThrownTridentRenderer;
import net.minecraft.client.renderer.entity.state.ThrownTridentRenderState;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.client.GlintRendering;
import pepjebs.enchant_the_rainbow.core.GlintColors;

@Mixin(ThrownTridentRenderer.class)
public class ThrownTridentRendererMixin {
    private static final String SUBMIT = "submit(Lnet/minecraft/client/renderer/entity/state/ThrownTridentRenderState;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;Lnet/minecraft/client/renderer/state/level/CameraRenderState;)V";

    @Inject(method = "extractRenderState(Lnet/minecraft/world/entity/projectile/arrow/ThrownTrident;Lnet/minecraft/client/renderer/entity/state/ThrownTridentRenderState;F)V",
            at = @At("TAIL"))
    private void enchantTheRainbow$extractColor(ThrownTrident trident, ThrownTridentRenderState state, float partialTick, CallbackInfo ci) {
        ((GlintRendering.ColoredState) state).enchantTheRainbow$setGlintColor(
                ((GlintColors.SyncedGlintColor) trident).enchantTheRainbow$getSyncedGlintColor());
    }

    @Inject(method = SUBMIT, at = @At("HEAD"))
    private void enchantTheRainbow$pushColor(ThrownTridentRenderState state, PoseStack poseStack,
                                             SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        GlintRendering.SUBMITTING.push(((GlintRendering.ColoredState) state).enchantTheRainbow$getGlintColor());
    }

    @Inject(method = SUBMIT, at = @At("RETURN"))
    private void enchantTheRainbow$popColor(ThrownTridentRenderState state, PoseStack poseStack,
                                            SubmitNodeCollector collector, CameraRenderState camera, CallbackInfo ci) {
        GlintRendering.SUBMITTING.pop();
    }

    @Redirect(method = SUBMIT, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;entitySolidGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$glint(Identifier texture) {
        return GlintRendering.colored(RenderTypes.entitySolidGlint(texture), GlintRendering.SUBMITTING.peek());
    }
}
