package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.special.TridentSpecialRenderer;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(TridentSpecialRenderer.class)
public class TridentSpecialRendererMixin {
    @Redirect(method = "submit", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;entitySolidGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$glint(Identifier texture) {
        return GlintRendering.colored(RenderTypes.entitySolidGlint(texture), GlintRendering.SUBMITTING.peek());
    }
}
