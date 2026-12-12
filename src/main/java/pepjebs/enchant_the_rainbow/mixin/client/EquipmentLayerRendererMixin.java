package pepjebs.enchant_the_rainbow.mixin.client;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.model.Model;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.layers.EquipmentLayerRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import pepjebs.enchant_the_rainbow.client.GlintRendering;
import pepjebs.enchant_the_rainbow.core.GlintColors;

/** Armor, elytra, horse and wolf armor all render through here. */
@Mixin(EquipmentLayerRenderer.class)
public class EquipmentLayerRendererMixin {
    private static final String RENDER_LAYERS = "renderLayers(Lnet/minecraft/client/resources/model/EquipmentClientInfo$LayerType;Lnet/minecraft/resources/ResourceKey;Lnet/minecraft/client/model/Model;Ljava/lang/Object;Lnet/minecraft/world/item/ItemStack;Lcom/mojang/blaze3d/vertex/PoseStack;Lnet/minecraft/client/renderer/SubmitNodeCollector;ILnet/minecraft/resources/Identifier;II)I";

    @Inject(method = RENDER_LAYERS, at = @At("HEAD"))
    private void enchantTheRainbow$pushColor(EquipmentClientInfo.LayerType layerType, ResourceKey<EquipmentAsset> asset,
                                             Model<?> model, Object state, ItemStack stack, PoseStack poseStack,
                                             SubmitNodeCollector collector, int light, Identifier texture,
                                             int outline, int order, CallbackInfoReturnable<Integer> ci) {
        GlintRendering.SUBMITTING.push(GlintColors.id(stack));
    }

    @Inject(method = RENDER_LAYERS, at = @At("RETURN"))
    private void enchantTheRainbow$popColor(EquipmentClientInfo.LayerType layerType, ResourceKey<EquipmentAsset> asset,
                                            Model<?> model, Object state, ItemStack stack, PoseStack poseStack,
                                            SubmitNodeCollector collector, int light, Identifier texture,
                                            int outline, int order, CallbackInfoReturnable<Integer> ci) {
        GlintRendering.SUBMITTING.pop();
    }

    @Redirect(method = RENDER_LAYERS, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;armorCutoutNoCullGlint(Lnet/minecraft/resources/Identifier;)Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$glint(Identifier tex) {
        return GlintRendering.colored(RenderTypes.armorCutoutNoCullGlint(tex), GlintRendering.SUBMITTING.peek());
    }

    @Redirect(method = RENDER_LAYERS, at = @At(value = "INVOKE",
            target = "Lnet/minecraft/client/renderer/rendertype/RenderTypes;trimmedArmorGlint()Lnet/minecraft/client/renderer/rendertype/RenderType;"))
    private RenderType enchantTheRainbow$trimGlint() {
        return GlintRendering.colored(RenderTypes.trimmedArmorGlint(), GlintRendering.SUBMITTING.peek());
    }
}
