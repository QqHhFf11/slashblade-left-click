package com.qhf.leftsb;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.CycleButton;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraftforge.client.ConfigScreenHandler;
import net.minecraftforge.fml.ModLoadingContext;

public final class ClientConfigScreen extends Screen {
    private final Screen parent;
    private boolean pendingValue;

    private ClientConfigScreen(Screen parent) {
        super(Component.translatable("leftsb.configuration.title"));
        this.parent = parent;
        this.pendingValue = ClientConfig.allowOffhandRightClick();
    }

    public static void register() {
        ModLoadingContext.get().registerExtensionPoint(
                ConfigScreenHandler.ConfigScreenFactory.class,
                () -> new ConfigScreenHandler.ConfigScreenFactory((minecraft, parent) -> new ClientConfigScreen(parent)));
    }

    @Override
    protected void init() {
        int controlWidth = Math.min(280, width - 20);
        addRenderableWidget(CycleButton.onOffBuilder()
                .withInitialValue(pendingValue)
                .withTooltip(value -> Tooltip.create(Component.translatable(
                        "leftsb.configuration.allowOffhandRightClick.tooltip")))
                .create((width - controlWidth) / 2, height / 2 - 14, controlWidth, 20,
                        Component.translatable("leftsb.configuration.allowOffhandRightClick"),
                        (button, value) -> pendingValue = value));
        addRenderableWidget(Button.builder(CommonComponents.GUI_DONE, button -> {
            ClientConfig.ALLOW_OFFHAND_RIGHT_CLICK.set(pendingValue);
            ClientConfig.SPEC.save();
            onClose();
        }).bounds(width / 2 - 100, height - 32, 200, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        renderBackground(graphics);
        graphics.drawCenteredString(font, title, width / 2, 20, 0xFFFFFF);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void onClose() {
        minecraft.setScreen(parent);
    }
}
