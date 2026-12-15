package cc.squall.lithosphere.core.displays.clickgui.dropdown.helpers;

import cc.squall.lithosphere.features.Feature;
import cc.squall.lithosphere.utils.render.ColorUtil;
import cc.squall.lithosphere.utils.render.components.BorderedBoxComponent;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class Category {
    public final Feature.Category category;

    public Category(Feature.Category category) {
        this.category = category;
    }

    public void draw(GuiGraphicsExtractor g, float x, float y, float w, float h) {
        new BorderedBoxComponent(x, y, w, h, ColorUtil.PANEL.getRGB(), ColorUtil.ACCENT.getRGB()).draw(g, 0);
        Font font = Minecraft.getInstance().font;
        String name = category.name();
        g.text(font, name, (int) (x + (w - font.width(name)) / 2f), (int) (y + (h - font.lineHeight) / 2f), 0xFFFFFFFF);
    }
}
