package de.dafuqs.additionalentityattributes.mixin.neoforge;

import java.util.List;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import de.dafuqs.additionalentityattributes.AdditionalEntityAttributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

import net.minecraft.core.Holder;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.level.material.Fluid;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @ModifyArg(method = "travelInWater", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/LivingEntity;moveRelative(FLnet/minecraft/world/phys/Vec3;)V", ordinal = 0))
    public float additionalEntityAttributes$waterSpeed(float original) {
        AttributeInstance waterSpeed = ((LivingEntity) (Object) this).getAttribute(AdditionalEntityAttributes.WATER_SPEED);
        if (waterSpeed == null) {
            return original;
        } else {
            if (waterSpeed.getBaseValue() != original) {
                waterSpeed.setBaseValue(original);
            }
            return (float) waterSpeed.getValue();
        }
    }

    @ModifyArg(method = "travelInLava", at = @At(target = "Lnet/minecraft/world/phys/Vec3;scale(D)Lnet/minecraft/world/phys/Vec3;", value = "INVOKE", ordinal = 0))
    private double additionalEntityAttributes$increasedLavaSpeed(double original) {
        AttributeInstance lavaSpeed = ((LivingEntity) (Object) this).getAttribute(AdditionalEntityAttributes.LAVA_SPEED);
        if (lavaSpeed == null) {
            return original;
        } else {
            if (lavaSpeed.getBaseValue() != original) {
                lavaSpeed.setBaseValue(original);
            }
            return lavaSpeed.getValue();
        }
    }

    // FIXME 26.4: Copied directly from Fabric, but NeoForge is bound to refactor this, probably.
    @ModifyExpressionValue(method = "jumpInLiquid", at = @At(value = "CONSTANT", args = "doubleValue=0.03999999910593033D"))
    public double additionalEntityAttributes$modifyUpwardSwimming(double original, List<Holder<Fluid>> fluidTypes) {
        for (Holder<Fluid> fluidType : fluidTypes) {
            if (fluidType.is(FluidTags.WATER)) {
                AttributeInstance waterSpeed = ((LivingEntity) (Object) this).getAttribute(AdditionalEntityAttributes.WATER_SPEED);
                if (waterSpeed == null) {
                    return original;
                } else {
                    if (waterSpeed.getBaseValue() != original) {
                        waterSpeed.setBaseValue(original);
                    }
                    return waterSpeed.getValue();
                }
            }
        }

        return original;
    }

    @ModifyExpressionValue(method = "goDownInWater", at = @At(value = "CONSTANT", args = "doubleValue=-0.03999999910593033D"))
    public double additionalEntityAttributes$knockDownwards(double original) {
        AttributeInstance waterSpeed = ((LivingEntity) (Object) this).getAttribute(AdditionalEntityAttributes.WATER_SPEED);
        if (waterSpeed == null) {
            return original;
        } else {
            if (waterSpeed.getBaseValue() != -original) {
                waterSpeed.setBaseValue(-original);
            }
            return -waterSpeed.getValue();
        }
    }
}