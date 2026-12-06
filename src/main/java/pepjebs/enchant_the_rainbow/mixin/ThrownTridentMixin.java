package pepjebs.enchant_the_rainbow.mixin;

import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.entity.projectile.arrow.ThrownTrident;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import pepjebs.enchant_the_rainbow.core.GlintColors;

/** Syncs the trident's glint colour to clients, which otherwise never see the thrown item stack. */
@Mixin(ThrownTrident.class)
public abstract class ThrownTridentMixin extends AbstractArrow implements GlintColors.SyncedGlintColor {
    @Unique
    private static final EntityDataAccessor<Integer> ENCHANT_THE_RAINBOW$GLINT_COLOR =
            SynchedEntityData.defineId(ThrownTrident.class, EntityDataSerializers.INT);

    protected ThrownTridentMixin(EntityType<? extends AbstractArrow> type, Level level) {
        super(type, level);
    }

    @Override
    public int enchantTheRainbow$getSyncedGlintColor() {
        return this.entityData.get(ENCHANT_THE_RAINBOW$GLINT_COLOR);
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void enchantTheRainbow$define(SynchedEntityData.Builder builder, CallbackInfo ci) {
        builder.define(ENCHANT_THE_RAINBOW$GLINT_COLOR, -1);
    }

    @Inject(method = {
            "<init>(Lnet/minecraft/world/level/Level;Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/ItemStack;)V",
            "<init>(Lnet/minecraft/world/level/Level;DDDLnet/minecraft/world/item/ItemStack;)V"
    }, at = @At("RETURN"))
    private void enchantTheRainbow$initColor(CallbackInfo ci) {
        this.entityData.set(ENCHANT_THE_RAINBOW$GLINT_COLOR, GlintColors.id(this.getPickupItemStackOrigin()));
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void enchantTheRainbow$loadColor(ValueInput input, CallbackInfo ci) {
        this.entityData.set(ENCHANT_THE_RAINBOW$GLINT_COLOR, GlintColors.id(this.getPickupItemStackOrigin()));
    }
}
