package com.rinri8764.blocksizemod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BlockSizeMod implements ModInitializer {
	public static final String MOD_ID = "blocksizemod";

	private static final double SCALE_FACTOR_ON_BREAK = 0.99;

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("BlockSizeMod initialized");

		PlayerBlockBreakEvents.AFTER.register((world, player, pos, state, blockEntity) ->
				ScaleManager.multiplyScale(player, SCALE_FACTOR_ON_BREAK));

		ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
			if (!ModConfig.keepScaleOnRespawn) {
				return;
			}

			ScaleManager.setScale(newPlayer, ScaleManager.getScale(oldPlayer));
		});
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
