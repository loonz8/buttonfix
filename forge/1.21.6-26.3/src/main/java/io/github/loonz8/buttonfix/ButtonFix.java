package io.github.loonz8.buttonfix;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.ComponentPath;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.AbstractSliderButton;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.InputEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.eventbus.api.listener.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod(ButtonFix.MODID)
public final class ButtonFix {
    public static final String MODID = "buttonfix";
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

    @Mod.EventBusSubscriber(modid = MODID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        static void onKeyPressed(InputEvent.Key event) {
            int key = event.getKey();
            if (event.getAction() == InputConstants.PRESS && Minecraft.getInstance().screen != null
                    && (key == InputConstants.KEY_RETURN || key == InputConstants.KEY_NUMPADENTER || key == InputConstants.KEY_SPACE)) {
                selectionKeyPressed = true;
            }
        }

        @SubscribeEvent
        static void onMouseClicked(ScreenEvent.MouseButtonPressed.Post event) {
            selectionKeyPressed = false;
            if (!event.wasHandled()) {
                clearFocus(event.getScreen());
            }
        }

        @SubscribeEvent
        static void onRenderPre(ScreenEvent.Render.Pre event) {
            maskFocus(event.getScreen());
        }

        @SubscribeEvent
        static void onRenderPost(ScreenEvent.Render.Post event) {
            restoreFocus();
        }
    }
}
