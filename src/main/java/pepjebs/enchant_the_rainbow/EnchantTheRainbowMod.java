package pepjebs.enchant_the_rainbow;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import pepjebs.enchant_the_rainbow.item.NetherStarFragmentItem;

public class EnchantTheRainbowMod implements ModInitializer {

    public static final String MOD_ID = "enchant_the_rainbow";
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);
    /** Pre-26.3 versions stored the colour id as an int in custom data under this key. */
    public static final String LEGACY_GLINT_COLOR_TAG = MOD_ID + ":GlintColor";

    public static final DataComponentType<DyeColor> GLINT_COLOR = Registry.register(
            BuiltInRegistries.DATA_COMPONENT_TYPE,
            Identifier.fromNamespaceAndPath(MOD_ID, "glint_color"),
            DataComponentType.<DyeColor>builder()
                    .persistent(DyeColor.CODEC)
                    .networkSynchronized(DyeColor.STREAM_CODEC)
                    .build());

    public static final ResourceKey<Item> NETHER_STAR_FRAGMENT_KEY =
            ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, "nether_star_fragment"));

    public static final Item NETHER_STAR_FRAGMENT = Registry.register(
            BuiltInRegistries.ITEM,
            NETHER_STAR_FRAGMENT_KEY,
            new NetherStarFragmentItem(new Item.Properties().setId(NETHER_STAR_FRAGMENT_KEY).rarity(Rarity.UNCOMMON)));

    // CreativeModeTabs keeps its keys private in 26.3
    private static final ResourceKey<CreativeModeTab> INGREDIENTS_TAB =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("ingredients"));

    @Override
    public void onInitialize() {
        CreativeModeTabEvents.modifyOutputEvent(INGREDIENTS_TAB).register(output ->
                output.insertAfter(Items.NETHER_STAR, NETHER_STAR_FRAGMENT));
    }
}
