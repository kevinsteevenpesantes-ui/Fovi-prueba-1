package com.oscuridad.client;

import com.oscuridad.OscuridadMod;
import com.oscuridad.entity.SombraSpiderEntity;
import net.minecraft.client.render.entity.EntityRendererFactory;
import net.minecraft.client.render.entity.MobEntityRenderer;
import net.minecraft.client.render.entity.state.LivingEntityRenderState;
import net.minecraft.util.Identifier;

public class SombraSpiderRenderer extends MobEntityRenderer<SombraSpiderEntity, LivingEntityRenderState, SombraSpiderModel> {
    private static final Identifier TEXTURE = OscuridadMod.id("textures/entity/arana_cobblestone_sombras.png");

    public SombraSpiderRenderer(EntityRendererFactory.Context context) {
        super(context, new SombraSpiderModel(context.getPart(ModModelLayers.ARANA_SOMBRAS)), 1.0F);
    }

    @Override
    public LivingEntityRenderState createRenderState() {
        return new LivingEntityRenderState();
    }

    @Override
    public Identifier getTexture(LivingEntityRenderState state) {
        return TEXTURE;
    }
}
