package cc.squall.lithosphere.utils.LWJGL.input;

import cc.squall.lithosphere.utils.datatypes.collections.BiMap;
import lombok.Getter;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;

public class KeyUtil {

    private static final BiMap<String, String> KEYCODE_MAP = new KeyUtil().getKeycodeMap();

    public static String capitalize(String s) {
        if (s == null || s.isEmpty()) return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }

    public BiMap<String, String> getKeycodeMap() {
        BiMap<String, String> map = new BiMap<>();
        map.put("0", "KEY_NONE");
        map.put("4", "KEY_A");
        map.put("5", "KEY_B");
        map.put("6", "KEY_C");
        map.put("7", "KEY_D");
        map.put("8", "KEY_E");
        map.put("9", "KEY_F");
        map.put("10", "KEY_G");
        map.put("11", "KEY_H");
        map.put("12", "KEY_I");
        map.put("13", "KEY_J");
        map.put("14", "KEY_K");
        map.put("15", "KEY_L");
        map.put("16", "KEY_M");
        map.put("17", "KEY_N");
        map.put("18", "KEY_O");
        map.put("19", "KEY_P");
        map.put("20", "KEY_Q");
        map.put("21", "KEY_R");
        map.put("22", "KEY_S");
        map.put("23", "KEY_T");
        map.put("24", "KEY_U");
        map.put("25", "KEY_V");
        map.put("26", "KEY_W");
        map.put("27", "KEY_X");
        map.put("28", "KEY_Y");
        map.put("29", "KEY_Z");
        map.put("30", "KEY_1");
        map.put("31", "KEY_2");
        map.put("32", "KEY_3");
        map.put("33", "KEY_4");
        map.put("34", "KEY_5");
        map.put("35", "KEY_6");
        map.put("36", "KEY_7");
        map.put("37", "KEY_8");
        map.put("38", "KEY_9");
        map.put("39", "KEY_0");
        map.put("40", "KEY_RETURN");
        map.put("41", "KEY_ESCAPE");
        map.put("42", "KEY_BACKSPACE");
        map.put("43", "KEY_TAB");
        map.put("44", "KEY_SPACE");
        map.put("45", "KEY_MINUS");
        map.put("46", "KEY_EQUALS");
        map.put("47", "KEY_LBRACKET");
        map.put("48", "KEY_RBRACKET");
        map.put("49", "KEY_BACKSLASH");
        map.put("51", "KEY_SEMICOLON");
        map.put("52", "KEY_APOSTROPHE");
        map.put("53", "KEY_GRAVE");
        map.put("54", "KEY_COMMA");
        map.put("55", "KEY_PERIOD");
        map.put("56", "KEY_SLASH");
        map.put("57", "KEY_CAPSLOCK");
        map.put("58", "KEY_F1");
        map.put("59", "KEY_F2");
        map.put("60", "KEY_F3");
        map.put("61", "KEY_F4");
        map.put("62", "KEY_F5");
        map.put("63", "KEY_F6");
        map.put("64", "KEY_F7");
        map.put("65", "KEY_F8");
        map.put("66", "KEY_F9");
        map.put("67", "KEY_F10");
        map.put("68", "KEY_F11");
        map.put("69", "KEY_F12");
        map.put("70", "KEY_PRINTSCREEN");
        map.put("71", "KEY_SCROLLLOCK");
        map.put("72", "KEY_PAUSE");
        map.put("73", "KEY_INSERT");
        map.put("74", "KEY_HOME");
        map.put("75", "KEY_PAGEUP");
        map.put("76", "KEY_DELETE");
        map.put("77", "KEY_END");
        map.put("78", "KEY_PAGEDOWN");
        map.put("79", "KEY_RIGHT");
        map.put("80", "KEY_LEFT");
        map.put("81", "KEY_DOWN");
        map.put("82", "KEY_UP");
        map.put("83", "KEY_NUMLOCK");
        map.put("85", "KEY_MULTIPLY");
        map.put("87", "KEY_ADD");
        map.put("88", "KEY_NUMPADENTER");
        map.put("89", "KEY_NUMPAD1");
        map.put("90", "KEY_NUMPAD2");
        map.put("91", "KEY_NUMPAD3");
        map.put("92", "KEY_NUMPAD4");
        map.put("93", "KEY_NUMPAD5");
        map.put("94", "KEY_NUMPAD6");
        map.put("95", "KEY_NUMPAD7");
        map.put("96", "KEY_NUMPAD8");
        map.put("97", "KEY_NUMPAD9");
        map.put("98", "KEY_NUMPAD0");
        map.put("103", "KEY_NUMPADEQUALS");
        map.put("104", "KEY_F13");
        map.put("105", "KEY_F14");
        map.put("106", "KEY_F15");
        map.put("107", "KEY_F16");
        map.put("108", "KEY_F17");
        map.put("109", "KEY_F18");
        map.put("110", "KEY_F19");
        map.put("111", "KEY_F20");
        map.put("112", "KEY_F21");
        map.put("113", "KEY_F22");
        map.put("114", "KEY_F23");
        map.put("115", "KEY_F24");
        map.put("220", "KEY_NUMPADCOMMA");
        map.put("224", "KEY_LCONTROL");
        map.put("225", "KEY_LSHIFT");
        map.put("226", "KEY_LALT");
        map.put("227", "KEY_LGUI");
        map.put("228", "KEY_RCONTROL");
        map.put("229", "KEY_RSHIFT");
        map.put("230", "KEY_RALT");
        map.put("231", "KEY_RGUI");
        return map;
    }

    public static String findKeyString(int code) {
        return KEYCODE_MAP.get(String.valueOf(code));
    }
    public static int findKeycode(String name) {
        String code = KEYCODE_MAP.inverse(name);
        return code == null ? -1 : Integer.parseInt(code);
    }
    protected final Minecraft mc = Minecraft.getInstance();
    @Getter
    public Options keybinds = mc.options;
}
