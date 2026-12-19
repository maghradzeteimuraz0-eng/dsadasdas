package com.ghastbot;

import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GhastBot implements ModInitializer {
	public static final String MOD_ID = "ghastbot";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// Put your mod's setup code here (items, blocks, events, commands...).
		LOGGER.info("GhastBot loaded!");
	}
}
