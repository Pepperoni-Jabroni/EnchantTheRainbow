package pepjebs.enchant_the_rainbow.client;

import com.google.common.collect.MapMaker;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import net.minecraft.client.renderer.feature.ItemFeatureRenderer;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.Nullable;
import pepjebs.enchant_the_rainbow.EnchantTheRainbowMod;
import pepjebs.enchant_the_rainbow.mixin.client.RenderTypeAccessor;

import java.util.Map;

/**
 * 26.3 bakes the glint into each render type (e.g. itemCutoutGlint), sampling the vanilla glint texture.
 * A coloured glint is a copy of that render type (same RenderSetup) tagged with a colour; when such a
 * render type is prepared for drawing, the glint texture lookup is swapped for the coloured one.
 * <p>
 * Rendering is extract -> submit -> draw, so the stack colour is carried along: pushed while extracting
 * an item (stored on the layer state), pushed again while that layer submits, and remembered per
 * ItemFeatureRenderer.Submit until the batched draw picks the render type.
 */
public final class GlintRendering {
    private GlintRendering() {}

    private static final int COLORS = DyeColor.values().length;
    private static final Identifier[] TEXTURES = new Identifier[COLORS];
    static {
        for (DyeColor color : DyeColor.values()) {
            TEXTURES[color.getId()] = Identifier.fromNamespaceAndPath(
                    EnchantTheRainbowMod.MOD_ID, "textures/misc/glint_" + color.getName() + ".png");
        }
    }

    /** Colour of the stack whose item layers are currently being extracted (bundles nest, hence a stack). */
    public static final ColorStack EXTRACTING = new ColorStack();
    /** Colour of whatever is currently submitting render nodes. */
    public static final ColorStack SUBMITTING = new ColorStack();
    /** Colour of the render type currently being prepared for a draw. */
    public static final ThreadLocal<Integer> PREPARING = ThreadLocal.withInitial(() -> -1);
    /** Colour of the item submit currently being turned into geometry. */
    public static final ThreadLocal<Integer> DRAWING = ThreadLocal.withInitial(() -> -1);

    private static final Map<Object, Integer> SUBMIT_COLORS = new MapMaker().weakKeys().makeMap();
    private static final Map<RenderType, RenderType[]> VARIANTS = new MapMaker().weakKeys().makeMap();

    public static void tagSubmit(Object submit) {
        int color = SUBMITTING.peek();
        if (color >= 0) SUBMIT_COLORS.put(submit, color);
    }

    public static int submitColor(Object submit) {
        Integer color = SUBMIT_COLORS.get(submit);
        return color == null ? -1 : color;
    }

    /** The coloured copy of {@code base}, or {@code base} itself when there is no colour. */
    public static RenderType colored(@Nullable RenderType base, int color) {
        if (base == null || color < 0 || color >= COLORS) return base;
        RenderType[] variants = VARIANTS.computeIfAbsent(base, b -> new RenderType[COLORS]);
        RenderType variant = variants[color];
        if (variant == null) {
            RenderTypeAccessor accessor = (RenderTypeAccessor) base;
            variant = RenderType.create(accessor.enchantTheRainbow$getName() + "_etr_" + DyeColor.byId(color).getName(),
                    accessor.enchantTheRainbow$getState());
            ((ColoredRenderType) variant).enchantTheRainbow$setGlintColor(color);
            variants[color] = variant;
        }
        return variant;
    }

    public static Identifier swapGlintTexture(Identifier texture) {
        int color = PREPARING.get();
        if (color < 0 || color >= COLORS) return texture;
        if (texture.equals(ItemFeatureRenderer.ENCHANTED_GLINT_ITEM) || texture.equals(ItemFeatureRenderer.ENCHANTED_GLINT_ARMOR)) {
            return TEXTURES[color];
        }
        return texture;
    }

    public interface ColoredRenderType {
        int enchantTheRainbow$getGlintColor();
        void enchantTheRainbow$setGlintColor(int color);
    }

    public interface ColoredState {
        int enchantTheRainbow$getGlintColor();
        void enchantTheRainbow$setGlintColor(int color);
    }

    public static final class ColorStack {
        private final ThreadLocal<IntArrayList> stack = ThreadLocal.withInitial(IntArrayList::new);

        public void push(int color) { stack.get().push(color); }

        public void pop() {
            IntArrayList list = stack.get();
            if (!list.isEmpty()) list.popInt();
        }

        public int peek() {
            IntArrayList list = stack.get();
            return list.isEmpty() ? -1 : list.topInt();
        }
    }
}
