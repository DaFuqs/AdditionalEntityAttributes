package de.dafuqs.additionalentityattributes.mixin.neoforge;

import net.neoforged.neoforge.common.extensions.ILivingEntityExtension;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(ILivingEntityExtension.class)
public interface ILivingEntityExtensionMixin {

    // FIXME 26.4: Once NeoForge updates, fix this. In the meantime we're copying from Fabric.
    /*@ModifyExpressionValue(method = "jumpInFluid", at = @At(value = "CONSTANT", args = "doubleValue=0.03999999910593033D"))
    default double additionalEntityAttributes$modifyUpwardSwimming(double original, FluidType type) {
        if (type == NeoForgeMod.WATER_TYPE) {
            AttributeInstance waterSpeed = ((LivingEntity) (Object) this).getAttribute(AdditionalEntityAttributes.WATER_SPEED);
            if (waterSpeed == null) {
                return original;
            }
            if (waterSpeed.getBaseValue() != original) {
                waterSpeed.setBaseValue(original);
            }
            return waterSpeed.getValue();
        }
        return original;
    }

    @ModifyExpressionValue(method = "sinkInFluid", at = @At(value = "CONSTANT", args = "doubleValue=-0.03999999910593033D"))
    default double additionalEntityAttributes$knockDownwards(double original, FluidType type) {
        if (type == NeoForgeMod.WATER_TYPE) {
            AttributeInstance waterSpeed = ((LivingEntity) (Object) this).getAttribute(AdditionalEntityAttributes.WATER_SPEED);
            if (waterSpeed == null) {
                return original;
            }
            if (waterSpeed.getBaseValue() != -original) {
                waterSpeed.setBaseValue(-original);
            }
            return -waterSpeed.getValue();
        }
        return original;
    }*/
}