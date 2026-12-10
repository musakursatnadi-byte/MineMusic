package dev.minemusic.compat;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

/** Minecraft 1.21.1 – 1.21.8: a screen that does something when Enter is pressed. Key presses arrive as three numbers. */
public abstract class EnterKeyScreen extends Screen {
    protected EnterKeyScreen(Component title) {
        super(title);
    }

    /** Called when Enter (or the keypad's Enter) is pressed. */
    protected abstract void onEnter();

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        if (keyCode == InputConstants.KEY_RETURN || keyCode == InputConstants.KEY_NUMPADENTER) {
            onEnter();
            return true;
        }
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
