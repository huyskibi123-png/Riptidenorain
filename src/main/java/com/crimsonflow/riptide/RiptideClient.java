package com.crimsonflow.riptide;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RiptideClient implements ClientModInitializer {
    public static final String MOD_ID = "smartriptide";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitializeClient() {
        LOGGER.info("SmartRiptide loaded");
    }
}
