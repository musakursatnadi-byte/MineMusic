package dev.minemusic.devtest;

import com.mojang.blaze3d.pipeline.RenderTarget;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;

/** Self-test helpers for Minecraft 26.2+: the open screen lives on Gui, the render target on GameRenderer. */
final class TestCompat {
    private TestCompat() {
    }

    static Screen screen(Minecraft mc) {
        // Gui is created a little after Minecraft itself; NeoForge starts the test before that.
        return mc.gui == null ? null : mc.gui.screen();
    }

    static RenderTarget renderTarget(Minecraft mc) {
        return mc.gameRenderer.mainRenderTarget();
    }

    /** Removes chat lines and toasts (advancements and so on) so screenshots stay clean. */
    static void clearOverlays(Minecraft mc) {
        mc.gui.hud.getChat().clearMessages(false);
        mc.gui.toastManager().clear();
    }

    /** Presses a button as if Enter was pressed on it. */
    static void press(Button button) {
        button.onPress(enter());
    }

    /** An Enter key press. 26.4 gave KeyEvent a fourth (boolean) argument. */
    private static KeyEvent enter() {
        try {
            for (java.lang.reflect.Constructor<?> c : KeyEvent.class.getConstructors()) {
                if (c.getParameterCount() == 3) {
                    return (KeyEvent) c.newInstance(InputConstants.KEY_RETURN, 0, 0);
                }
                if (c.getParameterCount() == 4 && c.getParameterTypes()[3] == boolean.class) {
                    return (KeyEvent) c.newInstance(InputConstants.KEY_RETURN, 0, 0, false);
                }
            }
        } catch (ReflectiveOperationException e) {
            throw new IllegalStateException(e);
        }
        throw new IllegalStateException("KeyEvent kurucusu bulunamadı");
    }

    static void screenshot(Minecraft mc, String name) {
        Screenshot.grab(mc.gameDirectory, name, renderTarget(mc), 1, msg -> {
        });
    }
}
