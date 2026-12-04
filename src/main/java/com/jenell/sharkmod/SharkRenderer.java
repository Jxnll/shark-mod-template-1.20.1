package com.jenell.sharkmod;

import net.minecraft.client.render.entity.EntityRendererFactory;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class SharkRenderer extends GeoEntityRenderer<SharkEntity> {

    public SharkRenderer(EntityRendererFactory.Context context) {
        super(context, new SharkModel());
        this.shadowRadius = 0.7f;
    }
}
