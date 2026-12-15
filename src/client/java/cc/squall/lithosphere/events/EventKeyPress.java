package cc.squall.lithosphere.events;

import cc.squall.lithosphere.utils.LWJGL.input.Key;
import lombok.Getter;
import meteordevelopment.orbit.ICancellable;

@Getter
public class EventKeyPress implements ICancellable {
    private final Key key;
    private final int action;
    private final int modifiers;
    private boolean cancelled;

    public EventKeyPress(Key key, int action, int modifiers) {
        this.key = key;
        this.action = action;
        this.modifiers = modifiers;
    }

    @Override public void setCancelled(boolean cancelled) { this.cancelled = cancelled; }
}
