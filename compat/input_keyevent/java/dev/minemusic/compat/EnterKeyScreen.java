package dev.minemusic.compat;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.network.chat.Component;

/** Minecraft 1.21.9+: a screen that does something when Enter is pressed. Key presses arrive as a KeyEvent. */
public abstract class EnterKeyScreen extends Screen {
    protected EnterKeyScreen(Component title) {
        super(title);
    }

    /** Called when Enter (or the keypad's Enter) is pressed. */
    protected abstract void onEnter();

    @Override
    public boolean keyPressed(KeyEvent event) {
        // From Minecraft itself: the numbers changed in 26.3.
        if (event.key() == InputConstants.KEY_RETURN || event.key() == InputConstants.KEY_NUMPADENTER) {
            onEnter();
            return true;
        }
        return super.keyPressed(event);
    }
}
