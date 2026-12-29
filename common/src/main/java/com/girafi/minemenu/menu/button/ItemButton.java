package com.girafi.minemenu.menu.button;

import com.girafi.minemenu.helper.ItemRenderHelper;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;

import javax.annotation.Nonnull;

public class ItemButton extends Button {
    @Nonnull
    public ItemStack icon;

    public ItemButton(int xPos, int yPos, int width, int height, @Nonnull ItemStack icon, Button.OnPress handler) {
        super(xPos, yPos, width, height, Component.literal(""), handler, DEFAULT_NARRATION);
        this.icon = icon;
    }

    @Override
    protected void extractContents(@Nonnull GuiGraphicsExtractor guiGraphics) {
        if (this.visible) {
            this.extractDefaultSprite(guiGraphics);
            this.isHovered = guiGraphics.mouseX() >= this.getX() && guiGraphics.mouseY() >= this.getY() && guiGraphics.mouseX() < this.getX() + this.width && guiGraphics.mouseY() < this.getY() + this.height;

            if (this.icon.isEmpty()) {
                this.icon = new ItemStack(Blocks.STONE);
            }
            ItemRenderHelper.renderItem(guiGraphics, this.getX() + this.width / 2, this.getY() + this.height / 2, icon);
        }
    }
}