package cc.squall.lithosphere.features;

import cc.squall.lithosphere.Client;
import cc.squall.lithosphere.events.EventKeyPress;
import cc.squall.lithosphere.utils.LWJGL.input.Key;
import com.mojang.blaze3d.platform.InputConstants;
import meteordevelopment.orbit.EventHandler;
import net.minecraft.client.gui.screens.ChatScreen;

public class KeybindManager {

    private boolean created = false;

    public void start() {
        try {
            Client.getInstance().getFeatman().createFeatures();
            created = true;
        } catch (Exception e) {
            Client.log.error("le feature le no creation:", e);
        }
        Client.getInstance().getEventBus().subscribe(this);
    }

    @EventHandler
    public void onKeyPress(EventKeyPress event) {
        if (!created || event.getAction() != InputConstants.PRESS || Client.mc.gui.screen() instanceof ChatScreen || event.getKey() == null) {
            return;
        }

        boolean handled = false;
        for (Feature feature : Client.getInstance().getFeatman().getFeaturesMap().getValues()) {
            Key bind = feature.getBind();
            if (bind != null && bind.getKeycode() == event.getKey().getKeycode()) {
                feature.toggle();
                handled = true;
            }
        }
        if (handled) event.cancel();
    }
}