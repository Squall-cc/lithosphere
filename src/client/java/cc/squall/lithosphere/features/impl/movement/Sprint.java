package cc.squall.lithosphere.features.impl.movement;

import cc.squall.lithosphere.features.Feature;

public class Sprint extends Feature {
    public Sprint() {
        super("Sprint", "Sprints for you", Category.Movement);
    }

    @Override
    public void onUpdate() {
        if (mc.player == null) return;
        if (!mc.options.keySprint.isDown()) {
            mc.options.keySprint.setDown(true);
        }
    }
}
