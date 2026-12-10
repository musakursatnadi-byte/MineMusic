package dev.minemusic.devtest;

import com.mojang.blaze3d.pipeline.RenderTarget;
import java.lang.reflect.Method;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Self-test helpers for Minecraft 1.21.1 – 1.21.8: buttons are pressed without a key event. No gallery test here. */
final class TestCompat {
    private TestCompat() {
    }

    static Screen screen(Minecraft mc) {
        return mc.screen;
    }

    static RenderTarget renderTarget(Minecraft mc) {
        return mc.getMainRenderTarget();
    }

    static void press(Button button) {
        button.onPress();
    }

    /** Screenshot.grab got a downscale argument in 1.21.6, so the right one is looked up (dev runs use Mojang's names). */
    static void screenshot(Minecraft mc, String name) {
        Consumer<Component> done = msg -> {
        };
        try {
            for (Method grab : Screenshot.class.getMethods()) {
                Class<?>[] types = grab.getParameterTypes();
                if (!grab.getName().equals("grab") || types.length < 4 || types[1] != String.class) {
                    continue;
                }
                if (types.length == 4) {
                    grab.invoke(null, mc.gameDirectory, name, renderTarget(mc), done);
                } else if (types.length == 5 && types[3] == int.class) {
                    grab.invoke(null, mc.gameDirectory, name, renderTarget(mc), 1, done);
                } else {
                    continue;
                }
                return;
            }
            throw new IllegalStateException("Screenshot.grab bulunamadı");
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
    }
}
