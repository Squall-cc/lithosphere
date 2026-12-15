package cc.squall.lithosphere.utils.LWJGL.input;

import lombok.Getter;
public class Key {
    @Getter
    public int keycode;
    @Getter
    public String name;
    public Key(String s) {
        this.name = s;
        this.keycode = KeyUtil.findKeycode(s);
    }
    public Key(int s) {
        this.keycode = s;
        this.name = KeyUtil.findKeyString(s);
    }
    public Key(int s, String j) {
        this.keycode= s;
        this.name = j;
    }
    public Key(String j, int s) {
        this.keycode= s;
        this.name = j;
    }
}

