package pepjebs.enchant_the_rainbow.core;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;
import org.jetbrains.annotations.Nullable;
import pepjebs.enchant_the_rainbow.EnchantTheRainbowMod;

/** Common (both sides) helpers for reading the glint colour off a stack. */
public final class GlintColors {
    private GlintColors() {}

    @Nullable
    public static DyeColor get(@Nullable ItemStack stack) {
        if (stack == null || stack.isEmpty()) return null;
        DyeColor color = stack.get(EnchantTheRainbowMod.GLINT_COLOR);
        if (color != null) return color;
        // Items coloured before 26.3 kept the id in custom data
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null) return null;
        int id = data.copyTag().getIntOr(EnchantTheRainbowMod.LEGACY_GLINT_COLOR_TAG, -1);
        return id >= 0 && id < DyeColor.values().length ? DyeColor.byId(id) : null;
    }

    /** Colour id, or -1 when the stack has no glint colour. */
    public static int id(@Nullable ItemStack stack) {
        DyeColor color = get(stack);
        return color == null ? -1 : color.getId();
    }

    public static void set(ItemStack stack, DyeColor color) {
        stack.set(EnchantTheRainbowMod.GLINT_COLOR, color);
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data != null && data.copyTag().contains(EnchantTheRainbowMod.LEGACY_GLINT_COLOR_TAG)) {
            CustomData.update(DataComponents.CUSTOM_DATA, stack,
                    tag -> tag.remove(EnchantTheRainbowMod.LEGACY_GLINT_COLOR_TAG));
        }
    }

    /** Implemented on entities that sync their item's glint colour (thrown tridents). */
    public interface SyncedGlintColor {
        int enchantTheRainbow$getSyncedGlintColor();
    }
}
