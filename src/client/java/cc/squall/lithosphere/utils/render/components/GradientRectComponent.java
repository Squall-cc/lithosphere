package cc.squall.lithosphere.utils.render.components;

import cc.squall.lithosphere.utils.render.ColorUtil;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GradientRectComponent extends Component {
    private final int topColor, bottomColor;

    public GradientRectComponent(float x, float y, float width, float height) {
        this(x, y, width, height, ColorUtil.ACCENT.getRGB(), ColorUtil.ACCENT.darker().getRGB());
    }

    public GradientRectComponent(float x, float y, float width, float height, int topColor, int bottomColor) {
        super(x, y, width, height);
        this.topColor = topColor;
        this.bottomColor = bottomColor;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        graphics.fillGradient((int) x, (int) y, (int) (x + width), (int) (y + height), topColor, bottomColor);
    }
}
