package cc.squall.lithosphere.utils.render.components;

import cc.squall.lithosphere.utils.render.ColorUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class BorderedBoxComponent extends Component {
    private final int fillColor, borderColor;

    public BorderedBoxComponent(float x, float y, float width, float height) {
        this(x, y, width, height, ColorUtil.BUTTON.getRGB(), ColorUtil.BUTTON_OUTLINE.getRGB());
    }

    public BorderedBoxComponent(float x, float y, float width, float height, int fillColor, int borderColor) {
        super(x, y, width, height);
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        graphics.fill((int) x, (int) y, (int) (x + width), (int) (y + height), fillColor);
        graphics.outline((int) x, (int) y, (int) width, (int) height, borderColor);
    }
}
