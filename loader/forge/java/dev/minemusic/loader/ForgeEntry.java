package dev.minemusic.loader;

import dev.minemusic.MineMusicClient;
import net.minecraft.client.Minecraft;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.bus.BusGroup;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

/**
 * Forge's entry point for Minecraft 1.21.8+ (the newer event bus; 1.21.1 - 1.21.5 use loader/forge_eb6).
 * The keys and the song-name line are registered in the compat/keys_forge* and compat/hud_forge* folders.
 */
@Mod(MineMusicClient.MOD_ID)
public final class ForgeEntry {
    private static BusGroup modBusGroup;

    public ForgeEntry(FMLJavaModLoadingContext context) {
        modBusGroup = context.getModBusGroup();
        MineMusicClient.init();
        TickEvent.ClientTickEvent.Post.BUS.addListener(event -> MineMusicClient.endTick(Minecraft.getInstance()));
    }

    /** The mod's own bus group, for events that have no global bus in Minecraft 1.21.8 - 1.21.10. */
    public static BusGroup modBusGroup() {
        return modBusGroup;
    }
}
