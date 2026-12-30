package cc.squall.lithosphere.utils.render.components;

import cc.squall.lithosphere.utils.render.ColorUtil;
import cc.squall.lithosphere.utils.render.RenderUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;

public class GradientAccentBoxComponent extends Component {
    private final int fillColor, borderColor, accentColor;

    public GradientAccentBoxComponent(float x, float y, float width, float height) {
        this(x, y, width, height, ColorUtil.BUTTON.getRGB(), ColorUtil.BUTTON_OUTLINE.getRGB(), ColorUtil.ACCENT.getRGB());
    }

    public GradientAccentBoxComponent(float x, float y, float width, float height, int fillColor, int borderColor, int accentColor) {
        super(x, y, width, height);
        this.fillColor = fillColor;
        this.borderColor = borderColor;
        this.accentColor = accentColor;
    }

    @Override
    public void draw(GuiGraphicsExtractor graphics, float partialTick) {
        graphics.fill((int) x, (int) y, (int) (x + width), (int) (y + height), fillColor);
        graphics.outline((int) x, (int) y, (int) width, (int) height, borderColor);
        RenderUtils.drawCenteredGradientRect(graphics, x, y, width, 1, ColorUtil.changeAlpha(accentColor, 30), accentColor);
    }
}
