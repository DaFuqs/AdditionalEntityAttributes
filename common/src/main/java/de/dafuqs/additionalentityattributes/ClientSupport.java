package de.dafuqs.additionalentityattributes;

import org.joml.Math;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class ClientSupport {
    public static double getModelWidth(LivingEntityRenderState state, double original) {
        return Math.clamp(original * ((CustomValueRenderState) state).aea$getEntityWidth() * ((CustomValueRenderState) state).aea$getModelScale() * ((CustomValueRenderState) state).aea$getModelWidth(), Support.MIN_SCALE, Support.MAX_SCALE);
    }

    public static double getModelHeight(LivingEntityRenderState state, double original) {
        return Math.clamp(original * ((CustomValueRenderState) state).aea$getEntityHeight() * ((CustomValueRenderState) state).aea$getModelScale() * ((CustomValueRenderState) state).aea$getModelHeight(), Support.MIN_SCALE, Support.MAX_SCALE);
    }
}
