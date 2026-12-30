package cc.squall.lithosphere.utils.render;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.util.Mth;
import org.joml.Matrix3x2f;

import java.awt.*;
public class RenderUtils {

    public static float interpolate(float old,
                                    float now,
                                    float partialTicks) {

        return old + (now - old) * partialTicks;
    }


    public static float interpolateFloat(float oldValue, float newValue, double interpolationValue) {
        return (float) interpolate(oldValue, newValue, (float) interpolationValue);
    }

    public static float interpolateAngle(float prev, float current, float partialTicks) {
        return prev + Mth.wrapDegrees(current - prev) * partialTicks;
    }

    public static int interpolateInt(int oldValue, int newValue, double interpolationValue) {
        return (int) interpolate(oldValue, newValue, (float) interpolationValue);
    }

    public static Color applyOpacity(Color color, float opacity) {
        opacity = Math.clamp(opacity, 0, 1);
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), (int) (color.getAlpha() * opacity));
    }

    public static int applyOpacity(int color, float opacity) {
        Color old = new Color(color);
        return applyOpacity(old, opacity).getRGB();
    }

    public static Color interpolateColorC(Color color1, Color color2, float amount) {
        amount = Math.clamp(amount, 0, 1);
        return new Color(interpolateInt(color1.getRed(), color2.getRed(), amount),
                interpolateInt(color1.getGreen(), color2.getGreen(), amount),
                interpolateInt(color1.getBlue(), color2.getBlue(), amount),
                interpolateInt(color1.getAlpha(), color2.getAlpha(), amount));
    }

    public static Color interpolateColorHue(Color color1, Color color2, float amount) {
        amount = Math.clamp(amount, 0, 1);

        float[] color1HSB = Color.RGBtoHSB(color1.getRed(), color1.getGreen(), color1.getBlue(), null);
        float[] color2HSB = Color.RGBtoHSB(color2.getRed(), color2.getGreen(), color2.getBlue(), null);

        Color resultColor = Color.getHSBColor(interpolateFloat(color1HSB[0], color2HSB[0], amount),
                interpolateFloat(color1HSB[1], color2HSB[1], amount), interpolateFloat(color1HSB[2], color2HSB[2], amount));

        return applyOpacity(resultColor, interpolateInt(color1.getAlpha(), color2.getAlpha(), amount) / 255f);
    }

    public static Color interpolateColorsBackAndForth(int speed, int index, Color start, Color end, boolean trueColor) {
        // clamp between 1 10 for no divide by zero :scream: ooh scary
        int clampedSpeed = Math.clamp(speed, 1, 10);

        // step multiplier
        double speedMultiplier = clampedSpeed * 0.05;

        int angle = (int) ((System.currentTimeMillis() * speedMultiplier + index) % 360);
        angle = (angle >= 180 ? 360 - angle : angle) * 2;

        return trueColor ? interpolateColorHue(start, end, angle / 360f) : interpolateColorC(start, end, angle / 360f);
    }

    public static int interpolateColor(int from, int to, float fraction) {
        return interpolateColor(new Color(from, true), new Color(to, true), fraction);
    }

    public static int interpolateColor(Color from, Color to, float fraction) {
        fraction = clamp(fraction, 0.0F, 1.0F);
        int red = (int) (from.getRed() + (to.getRed() - from.getRed()) * fraction);
        int green = (int) (from.getGreen() + (to.getGreen() - from.getGreen()) * fraction);
        int blue = (int) (from.getBlue() + (to.getBlue() - from.getBlue()) * fraction);
        int alpha = (int) (from.getAlpha() + (to.getAlpha() - from.getAlpha()) * fraction);
        return new Color(red, green, blue, alpha).getRGB();
    }


    public static Color withAlphaColor(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha);
    }

    public static int withAlpha(Color color, int alpha) {
        return new Color(color.getRed(), color.getGreen(), color.getBlue(), alpha).getRGB();
    }

    public static double incValue(double value, double increment) {
        if (increment <= 0.0D) {
            return value;
        }
        return Math.round(value / increment) * increment;
    }

    public static void drawGradientRect(GuiGraphicsExtractor g, float x, float y, float w, float h, boolean sideways, int start, int end) {
        int x0 = (int) x, y0 = (int) y, x1 = (int) (x + w), y1 = (int) (y + h);
        if (!sideways) { g.fillGradient(x0, y0, x1, y1, start, end); return; }
        Matrix3x2f pose = new Matrix3x2f(g.pose());
        ScreenRectangle scissor = g.scissorStack.peek();
        ScreenRectangle raw = new ScreenRectangle(x0, y0, x1 - x0, y1 - y0).transformMaxBounds(pose);
        ScreenRectangle bounds = scissor != null ? scissor.intersection(raw) : raw;
        g.guiRenderState.addGuiElement(new GuiElementRenderState() {
            @Override public void buildVertices(com.mojang.blaze3d.vertex.VertexConsumer vc) {
                vc.addVertexWith2DPose(pose, x0, y0).setColor(start);
                vc.addVertexWith2DPose(pose, x0, y1).setColor(start);
                vc.addVertexWith2DPose(pose, x1, y1).setColor(end);
                vc.addVertexWith2DPose(pose, x1, y0).setColor(end);
            }
            @Override public com.mojang.renderpearl.api.pipeline.RenderPipeline pipeline() { return RenderPipelines.GUI; }
            @Override public TextureSetup textureSetup() { return TextureSetup.noTexture(); }
            @Override public ScreenRectangle scissorArea() { return scissor; }
            @Override public ScreenRectangle bounds() { return bounds; }
        });
    }

    public static void drawCenteredGradientRect(GuiGraphicsExtractor g, float x, float y, float w, float h, int edgeColor, int centerColor) {
        float half = w / 2f;
        drawGradientRect(g, x, y, half, h, true, edgeColor, centerColor);
        drawGradientRect(g, x + half, y, half, h, true, centerColor, edgeColor);
    }

    public static float clamp(float value, float min, float max) {
        return value < min ? min : Math.min(value, max);
    }


}
