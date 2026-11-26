package com.oscuridad.entity;

import net.minecraft.entity.EntityType;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.world.World;

/** Zombi con modelo propio. Hereda toda la IA y el comportamiento del zombi normal. */
public class CobbleZombieEntity extends ZombieEntity {
    public CobbleZombieEntity(EntityType<? extends ZombieEntity> type, World world) {
        super(type, world);
    }
}
