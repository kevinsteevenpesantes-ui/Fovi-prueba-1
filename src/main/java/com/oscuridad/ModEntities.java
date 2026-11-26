package com.oscuridad;

import com.oscuridad.entity.CobbleZombieEntity;
import com.oscuridad.entity.SombraSpiderEntity;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.object.builder.v1.entity.FabricDefaultAttributeRegistry;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.SpawnLocationTypes;
import net.minecraft.entity.SpawnRestriction;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.mob.SpiderEntity;
import net.minecraft.entity.mob.ZombieEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.world.Heightmap;

public class ModEntities {
    public static final EntityType<CobbleZombieEntity> ZOMBIE_OSCURO = register("zombie_cobblestone_oscuro",
            EntityType.Builder.create(CobbleZombieEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F));
    public static final EntityType<CobbleZombieEntity> ZOMBIE_CONSUMIDO = register("zombie_cobblestone_consumido",
            EntityType.Builder.create(CobbleZombieEntity::new, SpawnGroup.MONSTER).dimensions(0.6F, 1.95F));
    public static final EntityType<SombraSpiderEntity> ARANA_SOMBRAS = register("arana_cobblestone_sombras",
            EntityType.Builder.create(SombraSpiderEntity::new, SpawnGroup.MONSTER).dimensions(1.6F, 1.0F));

    private static <T extends Entity> EntityType<T> register(String name, EntityType.Builder<T> builder) {
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, OscuridadMod.id(name));
        return Registry.register(Registries.ENTITY_TYPE, key, builder.build(key));
    }

    public static void register() {
        // Atributos (vida, daño...) basados en los del zombi y la araña normales
        FabricDefaultAttributeRegistry.register(ZOMBIE_OSCURO, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, 34.0)
                .add(EntityAttributes.ATTACK_DAMAGE, 5.0));
        FabricDefaultAttributeRegistry.register(ZOMBIE_CONSUMIDO, ZombieEntity.createZombieAttributes()
                .add(EntityAttributes.MAX_HEALTH, 24.0)
                .add(EntityAttributes.MOVEMENT_SPEED, 0.27));
        FabricDefaultAttributeRegistry.register(ARANA_SOMBRAS, SpiderEntity.createSpiderAttributes()
                .add(EntityAttributes.MAX_HEALTH, 24.0));

        // Dónde pueden aparecer
        SpawnRestriction.register(ZOMBIE_OSCURO, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);
        SpawnRestriction.register(ZOMBIE_CONSUMIDO, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);
        SpawnRestriction.register(ARANA_SOMBRAS, SpawnLocationTypes.ON_GROUND,
                Heightmap.Type.MOTION_BLOCKING_NO_LEAVES, HostileEntity::canSpawnInDark);

        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ZOMBIE_OSCURO, 12, 1, 3);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ZOMBIE_CONSUMIDO, 12, 1, 3);
        BiomeModifications.addSpawn(BiomeSelectors.foundInOverworld(), SpawnGroup.MONSTER, ARANA_SOMBRAS, 10, 1, 2);
    }
}
