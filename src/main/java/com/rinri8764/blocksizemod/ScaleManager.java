package com.rinri8764.blocksizemod;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.Attributes;

public final class ScaleManager {
	public static final double MIN_SCALE = 0.2;
	public static final double MAX_SCALE = 5.0;

	private ScaleManager() {
	}

	public static double getScale(LivingEntity entity) {
		AttributeInstance attribute = entity.getAttribute(Attributes.SCALE);
		return attribute != null ? attribute.getBaseValue() : 1.0;
	}

	public static void setScale(LivingEntity entity, double scale) {
		AttributeInstance attribute = entity.getAttribute(Attributes.SCALE);
		if (attribute == null) {
			return;
		}

		double clamped = Math.clamp(scale, MIN_SCALE, MAX_SCALE);
		attribute.setBaseValue(clamped);

		BlockSizeMod.LOGGER.debug("{} scale changed to {} (requested {})",
				entity.getName().getString(), clamped, scale);
	}

	public static void multiplyScale(LivingEntity entity, double factor) {
		setScale(entity, getScale(entity) * factor);
	}
}
