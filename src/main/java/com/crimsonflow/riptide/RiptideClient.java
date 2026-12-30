package com.crimsonflow.riptide;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class RiptideClient implements ClientModInitializer {
    public static final String MOD_ID = "smartriptide";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);
    private boolean keyScreenShown = false;

    @Override
    public void onInitializeClient() {
        LOGGER.info("SmartRiptide loaded - waiting for key");

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player == null || keyScreenShown) return;
            if (!KeyManager.isAuthorized()) {
                client.setScreen(new KeyScreen());
                keyScreenShown = true;
            }
        });
    }
}
