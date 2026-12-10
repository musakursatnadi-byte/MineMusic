package dev.minemusic.loader;

import dev.minemusic.MineMusicClient;
import net.minecraft.client.Minecraft;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Forge's entry point for Minecraft 1.21.1 - 1.21.5 (Forge 52 - 55, the older event bus).
 * The keys and the song-name line are registered in compat/keys_forge_eb6 and compat/hud_forge_eb6.
 */
@Mod(MineMusicClient.MOD_ID)
public final class ForgeEntry {
    private static IEventBus modBus;

    public ForgeEntry(FMLJavaModLoadingContext context) {
        modBus = context.getModEventBus();
        MineMusicClient.init();
        MinecraftForge.EVENT_BUS.addListener((TickEvent.ClientTickEvent.Post event) -> MineMusicClient.endTick(Minecraft.getInstance()));
    }

    /** The mod's own event bus, where key mappings and HUD layers are registered. */
    public static IEventBus modBus() {
        return modBus;
    }
}
