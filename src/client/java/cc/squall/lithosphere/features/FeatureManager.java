package cc.squall.lithosphere.features;

import cc.squall.lithosphere.Client;
import cc.squall.lithosphere.features.impl.misc.ClientCommands;
import cc.squall.lithosphere.features.impl.movement.Sprint;
import cc.squall.lithosphere.features.impl.render.ClickGUI;
import cc.squall.lithosphere.features.impl.render.Fullbright;
import cc.squall.lithosphere.features.impl.render.HUD;
import cc.squall.lithosphere.utils.datatypes.collections.BiMap;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class FeatureManager {

    @Getter
    private final BiMap<String, Feature> featuresMap = new BiMap<>();

    public void enable(String featureName) {
        Feature current = getFeature(featureName.toLowerCase());
        current.enable();
    }
    public void disable(String featureName) {
        Feature current = getFeature(featureName.toLowerCase());
        current.disable();
    }

    public boolean isEnabled(String featureName) {
        return getFeature(featureName.toLowerCase()).isEnabled();
    }
    public boolean isDisabled(String featureName) {
        return getFeature(featureName.toLowerCase()).isDisabled();
    }

    public List<Feature> getFeatures() {
        return new ArrayList<>(featuresMap.getValues());
    }
    public Feature getFeature(String featureName) {
        return featuresMap.get(featureName.toLowerCase());
    }
    public void create(Feature feature) {
        getFeaturesMap().put(feature.name.toLowerCase(), feature);
        feature.onCreation();
    }
    public void createFeatures() {
        create(new ClientCommands());
        if (Client.getInstance().devMode) {
            enable("ClientCommands");
        }

        create(new Sprint());
        create(new Fullbright());
        create(new HUD());
        create(new ClickGUI());
    }
}
