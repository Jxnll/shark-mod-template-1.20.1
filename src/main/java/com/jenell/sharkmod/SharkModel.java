package com.jenell.sharkmod;

import net.minecraft.util.Identifier;
import software.bernie.geckolib.model.GeoModel;

public class SharkModel extends GeoModel<SharkEntity> {

    @Override
    public Identifier getModelResource(SharkEntity animatable) {
        return new Identifier("sharkmod", "geo/shark.geo.json");
    }

    @Override
    public Identifier getTextureResource(SharkEntity animatable) {
        return new Identifier("sharkmod", "textures/shark.png");
    }

    @Override
    public Identifier getAnimationResource(SharkEntity animatable) {
        return new Identifier("sharkmod", "animations/shark.animation.json");
    }
}
