package cc.squall.lithosphere.features;

import cc.squall.lithosphere.Client;
import cc.squall.lithosphere.events.EventChatSend;
import cc.squall.lithosphere.events.EventKeyPress;
import cc.squall.lithosphere.utils.LWJGL.input.Key;
import cc.squall.lithosphere.utils.LWJGL.input.KeyUtil;
import meteordevelopment.orbit.EventHandler;

public class KeybindManager {

    public KeybindManager() {

    }

    FeatureManager featMan = Client.getInstance().getFeatman();

    private boolean created = false;
    public void start() {
        try {
            featMan.createFeatures();
            created = true;
        } catch ( Exception e
        ){
            System.out.println("modules were not able to be created:" + " " + e);
        }

    }

    @EventHandler
    public void onKeyPress(EventKeyPress event) {
        Key key = event.getKey();
        if (key != null && created) {
            for (Feature feature : featMan.getFeaturesMap().getValues()) {
                if (key == feature.getBind()) {
                    feature.setDisabled(feature.enabled);
                }
            }
        }

        event.cancel();
    }

}
