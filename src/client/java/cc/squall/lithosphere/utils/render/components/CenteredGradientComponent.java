package cc.squall.lithosphere.utils.render.components;

import cc.squall.lithosphere.utils.render.ColorUtil;
import cc.squall.lithosphere.utils.render.RenderUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class CenteredGradientComponent extends Component {
    private final int edgeColor, centerColor;

    public CenteredGradientComponent(float x, float y, float width, float height) {
        this(x, y, width, height, ColorUtil.ACCENT.getRGB(), ColorUtil.ACCENT.darker().getRGB());
    }

    public CenteredGradientComponent(float x, float y, float width, float height, int edgeColor, int centerColor) {
        super(x, y, width, height);
        this.edgeColor = edgeColor;
        this.centerColor = centerColor;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        RenderUtils.drawCenteredGradientRect(graphics, x, y, width, height, edgeColor, centerColor);
    }
}
