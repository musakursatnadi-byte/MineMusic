package dev.minemusic.compat;

import dev.minemusic.loader.NeoForgeEntry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;

/** NeoForge (Minecraft 1.21.1 - 1.21.8): key mappings are handed to NeoForge; a category is its translation key. */
public final class KeyCompat {
    private static final List<KeyMapping> MAPPINGS = new ArrayList<>();

    static {
        NeoForgeEntry.modBus().addListener((RegisterKeyMappingsEvent event) -> MAPPINGS.forEach(event::register));
    }

    private KeyCompat() {
    }

    public static KeyMapping register(String name, int key) {
        KeyMapping mapping = new KeyMapping(name, key, "key.category.minemusic.main");
        MAPPINGS.add(mapping);
        return mapping;
    }
}
