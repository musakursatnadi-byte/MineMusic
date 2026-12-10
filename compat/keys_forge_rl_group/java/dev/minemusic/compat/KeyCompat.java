package dev.minemusic.compat;

import dev.minemusic.loader.ForgeEntry;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;

/** Forge (Minecraft 1.21.9 - 1.21.10): key categories are registered objects named by a ResourceLocation. */
public final class KeyCompat {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(ResourceLocation.fromNamespaceAndPath("minemusic", "main"));
    private static final List<KeyMapping> MAPPINGS = new ArrayList<>();

    static {
        RegisterKeyMappingsEvent.getBus(ForgeEntry.modBusGroup()).addListener(event -> MAPPINGS.forEach(event::register));
    }

    private KeyCompat() {
    }

    public static KeyMapping register(String name, int key) {
        KeyMapping mapping = new KeyMapping(name, key, CATEGORY);
        MAPPINGS.add(mapping);
        return mapping;
    }
}
