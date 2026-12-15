package cc.squall.lithosphere.utils.render.components;

import cc.squall.lithosphere.utils.render.ColorUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class AccentBoxComponent extends Component {
    private final int fillColor, borderColor, accentColor;

    public AccentBoxComponent(float x, float y, float width, float height) {
        this(x, y, width, height, ColorUtil.PANEL.getRGB(), ColorUtil.BUTTON_OUTLINE.getRGB(), ColorUtil.ACCENT.getRGB());
    }

    public AccentBoxComponent(float x, float y, float width, float height, int fillColor, int borderColor, int accentColor) {
        super(x, y, width, height);
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        this.accentColor = accentColor;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        graphics.fill((int) x, (int) y, (int) (x + width), (int) (y + height), fillColor);
        graphics.outline((int) x, (int) y, (int) width, (int) height, borderColor);
        graphics.fill((int) x, (int) y, (int) (x + width), (int) y + 1, accentColor);
    }
}
