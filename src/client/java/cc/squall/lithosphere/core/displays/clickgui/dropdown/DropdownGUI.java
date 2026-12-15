package cc.squall.lithosphere.core.displays.clickgui.dropdown;

import cc.squall.lithosphere.core.displays.clickgui.ClickGUI;
import cc.squall.lithosphere.core.displays.clickgui.dropdown.helpers.Category;
import cc.squall.lithosphere.features.Feature;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.Arrays;
import java.util.List;

public class DropdownGUI extends ClickGUI {
    private final List<Category> categories = Arrays.stream(Feature.Category.values()).map(Category::new).toList();
    private final Screen screen = new Screen(Component.literal("ClickGUI")) {
        @Override
        public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float pt) {
            float x = (width - (categories.size() * 94f - 4f)) / 2f;
            for (Category c : categories) {
                c.draw(g, x, 24, 90, 16);
                x += 94f;
            }
        }
        @Override
        public void onClose() {
            super.onClose();
            var f = cc.squall.lithosphere.Client.getInstance().getFeatman().getFeature("ClickGUI");
            if (f != null && f.isEnabled()) f.disable();
        }
        @Override
        public boolean isPauseScreen() {
            return false;
        }
    };

    @Override
    public void show() {
        Minecraft mc = Minecraft.getInstance();
        mc.schedule(() -> mc.gui.setScreen(screen));
    }

    @Override
    public void hide() {
        Minecraft mc = Minecraft.getInstance();
        if (mc.gui.screen() == screen) mc.gui.setScreen(null);
    }
}
