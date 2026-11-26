package com.oscuridad.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.world.World;

/** Araña con modelo propio. Hereda la IA y la escalada de la araña normal. */
public class SombraSpiderEntity extends SpiderEntity {
    public SombraSpiderEntity(EntityType<? extends SpiderEntity> type, World world) {
        super(type, world);
    }
}
