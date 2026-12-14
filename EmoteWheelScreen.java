package com.randomvisls.gui;

import com.randomvisls.emotes.EmoteManager;
import com.randomvisls.emotes.EmoteManager.EmoteType;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class EmoteWheelScreen extends Screen {

    public EmoteWheelScreen() {
        super(Text.literal("Эмоции (B)"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = 85;
        int btnW = 170;
        int btnH = 20;
        int gap = 24;

        EmoteType[] types = {
            EmoteType.WAVE,
            EmoteType.SMILE,
            EmoteType.DANCE,
            EmoteType.DAB,
            EmoteType.SALUTE
        };

        for (int i = 0; i < types.length; i++) {
            final EmoteType emote = types[i];
            this.addDrawableChild(ButtonWidget.builder(Text.literal("§f" + emote.displayName), b -> {
                EmoteManager.playEmote(emote, 80);
                if (this.client != null) {
                    this.client.setScreen(null);
                }
            }).dimensions(centerX - btnW / 2, startY + i * gap, btnW, btnH).build());
        }

        this.addDrawableChild(ButtonWidget.builder(Text.literal("§cСтоп"), b -> {
            EmoteManager.stopEmote();
            if (this.client != null) {
                this.client.setScreen(null);
            }
        }).dimensions(centerX - btnW / 2, startY + types.length * gap + 6, btnW, btnH).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int cx = this.width / 2;

        context.fill(cx - 110, 20, cx + 110, 245, 0xD010101A);
        context.drawCenteredTextWithShadow(this.textRenderer, "§e§lЭМОЦИИ (ТОЛЬКО У ТЕБЯ)", cx, 28, 0xFFFF55);
        context.drawCenteredTextWithShadow(this.textRenderer, "§7Вид от 3-го лица (F5)", cx, 40, 0xAAAAAA);

        drawStickmanIcon(context, cx, 62);

        super.render(context, mouseX, mouseY, delta);
    }

    private void drawStickmanIcon(DrawContext ctx, int cx, int cy) {
        long time = System.currentTimeMillis() / 150;
        int waveOffset = (int) (Math.sin(time) * 4);

        ctx.fill(cx - 4, cy - 12, cx + 4, cy - 4, 0xFF55FFFF);
        ctx.fill(cx - 2, cy - 10, cx - 1, cy - 9, 0xFF101018);
        ctx.fill(cx + 1, cy - 10, cx + 2, cy - 9, 0xFF101018);
        ctx.fill(cx - 2, cy - 7, cx + 2, cy - 6, 0xFF101018);
        ctx.fill(cx - 1, cy - 4, cx + 1, cy + 7, 0xFFFFFFFF);
        ctx.fill(cx - 7, cy - 2, cx - 1, cy, 0xFFFFFFFF);
        ctx.fill(cx + 1, cy - 4 + waveOffset, cx + 7, cy - 2 + waveOffset, 0xFF55FF55);
        ctx.fill(cx - 4, cy + 7, cx - 1, cy + 14, 0xFFFFFFFF);
        ctx.fill(cx + 1, cy + 7, cx + 4, cy + 14, 0xFFFFFFFF);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
