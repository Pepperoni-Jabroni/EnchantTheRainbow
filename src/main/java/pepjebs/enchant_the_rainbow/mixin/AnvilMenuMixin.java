package pepjebs.enchant_the_rainbow.mixin;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AnvilMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.ItemCombinerMenu;
import net.minecraft.world.inventory.ItemCombinerMenuSlotDefinition;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.EnchantTheRainbowMod;
import pepjebs.enchant_the_rainbow.core.GlintColors;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin extends ItemCombinerMenu {

    @Shadow @Final private DataSlot cost;
    @Shadow private int repairItemCountCost;

    public AnvilMenuMixin(@Nullable MenuType<?> type, int containerId, Inventory inventory,
                          ContainerLevelAccess access, ItemCombinerMenuSlotDefinition slots) {
        super(type, containerId, inventory, access, slots);
    }

    @Inject(method = "createResult", at = @At("RETURN"))
    private void enchantTheRainbow$applyGlintColor(CallbackInfo ci) {
        ItemStack left = this.inputSlots.getItem(0);
        ItemStack right = this.inputSlots.getItem(1);
        if (left.isEmpty() || right.isEmpty()) return;
        DyeColor color = null;
        // Nether Star Fragment + dye -> coloured fragment
        if (left.is(EnchantTheRainbowMod.NETHER_STAR_FRAGMENT)) {
            color = right.get(DataComponents.DYE);
        }
        // Enchanted item + coloured fragment -> coloured glint
        if (color == null && left.hasFoil() && right.is(EnchantTheRainbowMod.NETHER_STAR_FRAGMENT)) {
            color = GlintColors.get(right);
        }
        if (color == null || color == GlintColors.get(left)) return;
        ItemStack result = left.copy();
        GlintColors.set(result, color);
        this.resultSlots.setItem(0, result);
        this.cost.set(1);
        this.repairItemCountCost = 1;
        this.broadcastChanges();
    }
}
