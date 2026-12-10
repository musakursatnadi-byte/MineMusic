package dev.minemusic.compat;

import dev.minemusic.hud.NowPlayingHud;
import dev.minemusic.loader.ForgeEntry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.AddGuiOverlayLayersEvent;

/** Forge (Minecraft 1.21.1 - 1.21.5): the song-name line is one more layer on top of the HUD. */
public final class HudCompat {
    private HudCompat() {
    }

    public static void register() {
        ForgeEntry.modBus().addListener((AddGuiOverlayLayersEvent event) -> event.getLayeredDraw().add(
                ResourceLocation.fromNamespaceAndPath("minemusic", "now_playing"),
                (LayeredDraw.Layer) (graphics, delta) -> draw(graphics)));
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

    private static void draw(GuiGraphics graphics) {
        Minecraft minecraft = Minecraft.getInstance();
        if (!minecraft.options.hideGui) {
            NowPlayingHud.render(painter(graphics, minecraft));
        }
    }
}
