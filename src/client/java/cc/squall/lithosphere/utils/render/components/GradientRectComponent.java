package cc.squall.lithosphere.utils.render.components;

import cc.squall.lithosphere.utils.render.ColorUtil;
import cc.squall.lithosphere.utils.render.RenderUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GradientRectComponent extends Component {
    private final int startColor, endColor;
    private final boolean sideways;

    public GradientRectComponent(float x, float y, float width, float height) {
        this(x, y, width, height, false, ColorUtil.ACCENT.getRGB(), ColorUtil.ACCENT.darker().getRGB());
    }

    public GradientRectComponent(float x, float y, float width, float height, int topColor, int bottomColor) {
        this(x, y, width, height, false, topColor, bottomColor);
    }

    public GradientRectComponent(float x, float y, float width, float height, boolean sideways, int startColor, int endColor) {
        super(x, y, width, height);
        this.sideways = sideways;
        this.startColor = startColor;
        this.endColor = endColor;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        RenderUtils.drawGradientRect(graphics, x, y, width, height, sideways, startColor, endColor);
    }
}
