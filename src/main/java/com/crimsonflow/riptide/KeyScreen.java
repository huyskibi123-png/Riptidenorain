package com.crimsonflow.riptide;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class KeyScreen extends Screen {
    private EditBox keyInput;
    private String status = "";

    public KeyScreen() {
        super(Component.literal("SmartRiptide Key System"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int cy = this.height / 2;

        keyInput = new EditBox(this.font, cx - 100, cy - 20, 200, 20, Component.literal("Key"));
        keyInput.setMaxLength(64);
        this.addRenderableWidget(keyInput);

        this.addRenderableWidget(Button.builder(
                Component.literal("Verify Key"),
                btn -> {
                    if (KeyManager.checkKey(keyInput.getValue())) {
                        status = "Key Accepted!";
                        this.onClose();
                    } else {
                        status = "Invalid Key!";
                    }
                }
        ).bounds(cx - 50, cy + 10, 100, 20).build());

        this.addRenderableWidget(Button.builder(
                Component.literal("Close"),
                btn -> this.onClose()
        ).bounds(cx - 50, cy + 40, 100, 20).build());
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        guiGraphics.drawCenteredString(this.font, "§d§lSmartRiptide Key System", this.width / 2, 20, 0xFFFFFF);
        guiGraphics.drawCenteredString(this.font, status, this.width / 2, this.height / 2 + 70, 0xFF5555);

        if (KeyManager.isAuthorized()) {
            long remaining = KeyManager.getRemainingTime();
            long hours = remaining / (60L * 60L * 1000L);
            long minutes = (remaining / (60L * 1000L)) % 60;
            guiGraphics.drawCenteredString(this.font, "§aTime left: " + hours + "h " + minutes + "m", this.width / 2, this.height / 2 + 90, 0x00FF00);
        }
    }
}
