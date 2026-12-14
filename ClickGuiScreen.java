package com.randomvisls.gui;

import com.randomvisls.config.ModConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {

    public ClickGuiScreen() {
        super(Text.literal("RANDOM VISLS - Настройки"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = 55;
        int btnW = 190;
        int btnH = 20;
        int gap = 24;

        this.addDrawableChild(ButtonWidget.builder(getToggleText("HUD", ModConfig.hudEnabled), b -> {
            ModConfig.hudEnabled = !ModConfig.hudEnabled;
            b.setMessage(getToggleText("HUD", ModConfig.hudEnabled));
        }).dimensions(centerX - btnW / 2, startY, btnW, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("Мини-карта", ModConfig.minimapEnabled), b -> {
            ModConfig.minimapEnabled = !ModConfig.minimapEnabled;
            b.setMessage(getToggleText("Мини-карта", ModConfig.minimapEnabled));
        }).dimensions(centerX - btnW / 2, startY + gap, btnW, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("Keystrokes", ModConfig.showKeystrokes), b -> {
            ModConfig.showKeystrokes = !ModConfig.showKeystrokes;
            b.setMessage(getToggleText("Keystrokes", ModConfig.showKeystrokes));
        }).dimensions(centerX - btnW / 2, startY + gap * 2, btnW, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("FPS и XYZ", ModConfig.showFps), b -> {
            ModConfig.showFps = !ModConfig.showFps;
            ModConfig.showCoords = ModConfig.showFps;
            b.setMessage(getToggleText("FPS и XYZ", ModConfig.showFps));
        }).dimensions(centerX - btnW / 2, startY + gap * 3, btnW, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("Zoom (C)", ModConfig.zoomEnabled), b -> {
            ModConfig.zoomEnabled = !ModConfig.zoomEnabled;
            b.setMessage(getToggleText("Zoom (C)", ModConfig.zoomEnabled));
        }).dimensions(centerX - btnW / 2, startY + gap * 4, btnW, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(getToggleText("Freelook (Alt)", ModConfig.freelookEnabled), b -> {
            ModConfig.freelookEnabled = !ModConfig.freelookEnabled;
            b.setMessage(getToggleText("Freelook (Alt)", ModConfig.freelookEnabled));
        }).dimensions(centerX - btnW / 2, startY + gap * 5, btnW, btnH).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("§eМеню эмоций (B)"), b -> {
            if (this.client != null) {
                this.client.setScreen(new EmoteWheelScreen());
            }
        }).dimensions(centerX - btnW / 2, startY + gap * 6 + 6, btnW, btnH).build());
    }

    private Text getToggleText(String name, boolean state) {
        return Text.literal(name + ": " + (state ? "§aВКЛ" : "§cВЫКЛ"));
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        context.fill(this.width / 2 - 115, 25, this.width / 2 + 115, 240, 0xCC12121C);
        context.drawCenteredTextWithShadow(this.textRenderer, "§b§lRANDOM VISLS §7v1.0", this.width / 2, 35, 0xFFFFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
