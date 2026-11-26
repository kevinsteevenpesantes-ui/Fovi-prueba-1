package com.oscuridad.client;

import com.oscuridad.OscuridadMod;
import net.minecraft.client.render.entity.model.EntityModelLayer;

public class ModModelLayers {
    public static final EntityModelLayer ZOMBIE_OSCURO =
            new EntityModelLayer(OscuridadMod.id("zombie_cobblestone_oscuro"), "main");
    public static final EntityModelLayer ZOMBIE_CONSUMIDO =
            new EntityModelLayer(OscuridadMod.id("zombie_cobblestone_consumido"), "main");
    public static final EntityModelLayer ARANA_SOMBRAS =
            new EntityModelLayer(OscuridadMod.id("arana_cobblestone_sombras"), "main");
}
