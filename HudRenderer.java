package com.randomvisls.hud;

import com.randomvisls.config.ModConfig;
import com.randomvisls.emotes.EmoteManager;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.block.MapColor;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.Heightmap;
import net.minecraft.world.World;

public class HudRenderer implements HudRenderCallback {

    @Override
    public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.player == null || client.world == null || client.options == null) return;
        if (client.options.hudHidden || !ModConfig.hudEnabled) return;

        TextRenderer textRenderer = client.textRenderer;
        if (textRenderer == null) return;

        int screenWidth = context.getScaledWindowWidth();
        int screenHeight = context.getScaledWindowHeight();

        context.fill(6, 6, 155, 22, 0x90101018);
        context.drawTextWithShadow(textRenderer, "§b§lRANDOM §f§lVISLS", 11, 10, 0xFFFFFF);

        int yOffset = 26;

        if (ModConfig.showFps) {
            int fps = client.getCurrentFps();
            context.fill(6, yOffset, 95, yOffset + 14, 0x80000000);
            context.drawTextWithShadow(textRenderer, "§7FPS: §f" + fps, 10, yOffset + 3, 0xFFFFFF);
            yOffset += 16;
        }

        if (ModConfig.showCoords) {
            BlockPos pos = client.player.getBlockPos();
            String coords = String.format("§7XYZ: §f%d %d %d", pos.getX(), pos.getY(), pos.getZ());
            context.fill(6, yOffset, 145, yOffset + 14, 0x80000000);
            context.drawTextWithShadow(textRenderer, coords, 10, yOffset + 3, 0xFFFFFF);
            yOffset += 16;
        }

        if (EmoteManager.isPlaying()) {
            String emoteText = "§e[Эмоция] §f" + EmoteManager.getCurrentEmote().displayName;
            context.fill(6, yOffset, 165, yOffset + 14, 0x90202030);
            context.drawTextWithShadow(textRenderer, emoteText, 10, yOffset + 3, 0xFFFF55);
        }

        if (ModConfig.showKeystrokes) {
            renderKeystrokes(context, textRenderer, client, 10, screenHeight - 65);
        }

        if (ModConfig.showArmor) {
            int armorX = screenWidth / 2 + 12;
            int armorY = screenHeight - 55;
            for (ItemStack armor : client.player.getArmorItems()) {
                if (armor != null && !armor.isEmpty()) {
                    context.drawItem(armor, armorX, armorY);
                    context.drawItemInSlot(textRenderer, armor, armorX, armorY);
                    armorX += 18;
                }
            }
        }

        if (ModConfig.minimapEnabled) {
            renderMinimap(context, textRenderer, client, screenWidth - 82, 8, 72);
        }
    }

    private void renderKeystrokes(DrawContext ctx, TextRenderer tr, MinecraftClient client, int x, int y) {
        drawKey(ctx, tr, "W", x + 20, y, 18, 18, client.options.forwardKey.isPressed());
        drawKey(ctx, tr, "A", x, y + 20, 18, 18, client.options.leftKey.isPressed());
        drawKey(ctx, tr, "S", x + 20, y + 20, 18, 18, client.options.backKey.isPressed());
        drawKey(ctx, tr, "D", x + 40, y + 20, 18, 18, client.options.rightKey.isPressed());
        drawKey(ctx, tr, "SPACE", x, y + 40, 58, 14, client.options.jumpKey.isPressed());
    }

    private void drawKey(DrawContext ctx, TextRenderer tr, String label, int x, int y, int w, int h, boolean pressed) {
        int bgColor = pressed ? 0xCCFFFFFF : 0x80101018;
        int txtColor = pressed ? 0xFF101018 : 0xFFFFFFFF;
        ctx.fill(x, y, x + w, y + h, bgColor);
        int textX = x + (w - tr.getWidth(label)) / 2;
        int textY = y + (h - 8) / 2;
        ctx.drawText(tr, label, textX, textY, txtColor, false);
    }

    private void renderMinimap(DrawContext ctx, TextRenderer tr, MinecraftClient client, int x, int y, int size) {
        ctx.fill(x - 2, y - 2, x + size + 2, y + size + 14, 0xB0101018);

        World world = client.world;
        if (world == null || client.player == null) return;

        BlockPos playerPos = client.player.getBlockPos();
        int radius = size / 2;
        int step = 2;

        for (int dx = -radius; dx < radius; dx += step) {
            for (int dz = -radius; dz < radius; dz += step) {
                int worldX = playerPos.getX() + dx;
                int worldZ = playerPos.getZ() + dz;
                if (!world.isChunkLoaded(worldX >> 4, worldZ >> 4)) continue;

                int topY = world.getTopY(Heightmap.Type.WORLD_SURFACE, worldX, worldZ) - 1;
                if (topY < world.getBottomY()) topY = world.getBottomY();

                BlockPos topPos = new BlockPos(worldX, topY, worldZ);
                MapColor mapColor = world.getBlockState(topPos).getMapColor(world, topPos);
                int argb = 0xFF000000 | mapColor.color;
                ctx.fill(x + radius + dx, y + radius + dz, x + radius + dx + step, y + radius + dz + step, argb);
            }
        }

        int cx = x + radius;
        int cy = y + radius;
        ctx.fill(cx - 2, cy - 2, cx + 2, cy + 2, 0xFFFF3333);

        String dir = client.player.getHorizontalFacing().asString().toUpperCase();
        ctx.drawCenteredTextWithShadow(tr, "§b" + dir, x + radius, y + size + 3, 0xFFFFFF);
    }
}
