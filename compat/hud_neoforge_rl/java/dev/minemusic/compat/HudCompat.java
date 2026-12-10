package dev.minemusic.compat;

import dev.minemusic.hud.NowPlayingHud;
import dev.minemusic.loader.NeoForgeEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;

/** NeoForge (Minecraft 1.21.1 - 1.21.10): the song-name line is one more HUD layer, drawn above all the others. */
public final class HudCompat {
    private HudCompat() {
    }

    public static void register() {
        NeoForgeEntry.modBus().addListener((RegisterGuiLayersEvent event) -> event.registerAboveAll(
                ResourceLocation.fromNamespaceAndPath("minemusic", "now_playing"),
                (graphics, delta) -> draw(graphics)));
    }

    private static void draw(GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!minecraft.options.hideGui) {
            NowPlayingHud.render(painter(graphics, minecraft));
        }
    }

    private static NowPlayingHud.Painter painter(GuiGraphics graphics, Minecraft minecraft) {
        return new NowPlayingHud.Painter() {
            @Override
            public void fill(int x1, int y1, int x2, int y2, int argb) {
                graphics.fill(x1, y1, x2, y2, argb);
            }

            @Override
            public void text(String text, int x, int y, int argb) {
                graphics.drawString(minecraft.font, text, x, y, argb, true);
            }
        };
    }
}
