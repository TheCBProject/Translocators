package codechicken.translocators.client.gui;

import codechicken.translocators.container.ContainerItemTranslocator;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class GuiTranslocator extends AbstractContainerScreen<ContainerItemTranslocator> {

    private static final Identifier BACKGROUND_TEXTURE = Identifier.withDefaultNamespace("textures/gui/container/dispenser.png");

    public GuiTranslocator(ContainerItemTranslocator container, Inventory playerInventory, Component title) {
        super(container, playerInventory, title);
        titleLabelX = 6;
        titleLabelY = 6;
        inventoryLabelX = 6;
        inventoryLabelX = 72;
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractBackground(graphics, mouseX, mouseY, a);
        graphics.blit(RenderPipelines.GUI_TEXTURED, BACKGROUND_TEXTURE, leftPos, topPos, 0, 0, imageWidth, imageHeight, 256, 256);
    }
}
