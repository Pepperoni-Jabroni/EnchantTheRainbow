package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(RenderSetup.class)
public class RenderSetupMixin {
    @ModifyArg(method = "prepareTextures", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/texture/TextureManager;getTexture(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/texture/AbstractTexture;"))
    private Identifier enchantTheRainbow$swapGlintTexture(Identifier texture) {
        return GlintRendering.swapGlintTexture(texture);
    }
}
