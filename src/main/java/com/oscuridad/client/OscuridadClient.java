package com.oscuridad.client;

import com.oscuridad.ModEntities;
import com.oscuridad.OscuridadMod;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityModelLayerRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;

public class OscuridadClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ZOMBIE_OSCURO, CobbleZombieModel::oscuroData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ZOMBIE_CONSUMIDO, CobbleZombieModel::consumidoData);
        EntityModelLayerRegistry.registerModelLayer(ModModelLayers.ARANA_SOMBRAS, SombraSpiderModel::getTexturedModelData);

        EntityRendererRegistry.register(ModEntities.ZOMBIE_OSCURO, ctx -> new CobbleZombieRenderer(ctx,
                ModModelLayers.ZOMBIE_OSCURO, OscuridadMod.id("textures/entity/zombie_cobblestone_oscuro.png")));
        EntityRendererRegistry.register(ModEntities.ZOMBIE_CONSUMIDO, ctx -> new CobbleZombieRenderer(ctx,
                ModModelLayers.ZOMBIE_CONSUMIDO, OscuridadMod.id("textures/entity/zombie_cobblestone_consumido.png")));
        EntityRendererRegistry.register(ModEntities.ARANA_SOMBRAS, SombraSpiderRenderer::new);
    }
}
