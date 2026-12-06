package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(ShieldSpecialRenderer.class)
public class ShieldSpecialRendererMixin {
    private static final String SUBMIT = "submit(Lnet/minecraft/core/component/DataComponentMap;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;IIZI)V";

    @Redirect(method = SUBMIT, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;entitySolidGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$glint(Identifier texture) {
        return GlintRendering.colored(RenderTypes.entitySolidGlint(texture), GlintRendering.SUBMITTING.peek());
    }

    @Redirect(method = SUBMIT, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;patternedShieldGlint()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$patternedGlint() {
        return GlintRendering.colored(RenderTypes.patternedShieldGlint(), GlintRendering.SUBMITTING.peek());
    }
}
