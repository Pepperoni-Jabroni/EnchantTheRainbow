package pepjebs.enchant_the_rainbow.mixin.client;

import net.minecraft.client.renderer.entity.state.ThrownTridentRenderState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import pepjebs.enchant_the_rainbow.client.GlintRendering;

@Mixin(ThrownTridentRenderState.class)
public class ThrownTridentRenderStateMixin implements GlintRendering.ColoredState {
    @Unique
    private int enchantTheRainbow$glintColor = -1;

    @Override
    public int enchantTheRainbow$getGlintColor() { return enchantTheRainbow$glintColor; }

    @Override
    public void enchantTheRainbow$setGlintColor(int color) { enchantTheRainbow$glintColor = color; }
}
