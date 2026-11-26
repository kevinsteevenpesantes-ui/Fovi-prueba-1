package com.oscuridad.client;

import com.oscuridad.entity.CobbleZombieEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.model.EntityModelLayer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class CobbleZombieRenderer extends MobEntityRenderer<CobbleZombieEntity, LivingEntityRenderState, CobbleZombieModel> {
    private final Identifier texture;

    public CobbleZombieRenderer(EntityRendererFactory.Context context, EntityModelLayer layer, Identifier texture) {
        super(context, new CobbleZombieModel(context.getPart(layer)), 0.6F);
        this.texture = texture;
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return this.texture;
    }
}
