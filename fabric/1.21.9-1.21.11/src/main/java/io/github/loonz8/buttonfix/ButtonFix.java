package io.github.loonz8.buttonfix;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenMouseEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;

public class ButtonFix implements ClientModInitializer {
    private static boolean selectionKeyPressed;
    private static GuiEventListener maskedWidget;

    private static boolean isMouseInput() {
        return !selectionKeyPressed && Minecraft.getInstance().getLastInputType().isMouse();
    }

    private static void maskFocus(Screen screen) {
        restoreFocus();
        if (!isMouseInput()) {
            return;
        }
        GuiEventListener focused = getFocusedWidget(screen);
        if (focused instanceof AbstractButton || focused instanceof AbstractSliderButton) {
            focused.setFocused(false);
            maskedWidget = focused;
        }
    }

    private static void restoreFocus() {
        if (maskedWidget != null) {
            maskedWidget.setFocused(true);
            maskedWidget = null;
        }
    }

    private static void clearFocus(Screen screen) {
        ComponentPath path = screen.getCurrentFocusPath();
        if (path != null) {
            path.applyFocus(false);
        }
    }

    private static GuiEventListener getFocusedWidget(Screen screen) {
        ComponentPath path = screen.getCurrentFocusPath();
        if (path == null) {
            return null;
        }
        while (path instanceof ComponentPath.Path p) {
            path = p.childPath();
        }
        return path.component();
    }

    @Override
    public void onInitializeClient() {
        ScreenEvents.BEFORE_INIT.register((client, screen, scaledWidth, scaledHeight) -> {
            ScreenEvents.beforeRender(screen).register((screenInstance, graphics, mouseX, mouseY, tickDelta) -> maskFocus(screenInstance));
            ScreenEvents.afterRender(screen).register((screenInstance, graphics, mouseX, mouseY, tickDelta) -> restoreFocus());

            ScreenKeyboardEvents.beforeKeyPress(screen).register((screenInstance, event) -> {
                if (event.isSelection()) {
                    selectionKeyPressed = true;
                }
            });


            ScreenMouseEvents.afterMouseClick(screen).register((screenInstance, context, consumed) -> {
                selectionKeyPressed = false;
                if (!consumed) {
                    clearFocus(screenInstance);
                }
                return consumed;
            });
        });
    }
}
