package dev.minemusic.compat;

import dev.minemusic.loader.ForgeEntry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;

/** Forge (Minecraft 1.21.8): key mappings are handed to Forge on the mod's bus group; a category is its translation key. */
public final class KeyCompat {
    private static final List<KeyMapping> MAPPINGS = new ArrayList<>();

    static {
        RegisterKeyMappingsEvent.getBus(ForgeEntry.modBusGroup()).addListener(event -> MAPPINGS.forEach(event::register));
    }

    private KeyCompat() {
    }

    public static KeyMapping register(String name, int key) {
        KeyMapping mapping = new KeyMapping(name, key, "key.category.minemusic.main");
        MAPPINGS.add(mapping);
        return mapping;
    }
}
