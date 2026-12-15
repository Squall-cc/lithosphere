package cc.squall.lithosphere.features.impl.render;

import cc.squall.lithosphere.core.displays.clickgui.dropdown.DropdownGUI;
import cc.squall.lithosphere.features.Feature;

public class ClickGUI extends Feature {

    public ClickGUI() {
        super("ClickGUI", Category.Render);
    }

    public DropdownGUI dropdown;

    public boolean clickguiEnabled = false;

    @Override
    public void onCreation() {
        dropdown = new DropdownGUI();
        dropdown.init();
    }

    @Override
    public void onEnable() {
        clickguiEnabled = true;
        dropdown.show();
    }

    @Override
    public void onDisable() {
        clickguiEnabled = false;
        dropdown.hide();
    }

}
