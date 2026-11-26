package com.oscuridad;

import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.MapColor;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.sound.BlockSoundGroup;

public class ModBlocks {
    public static final RegistryKey<Block> MINERAL_OSCURO_KEY =
            RegistryKey.of(RegistryKeys.BLOCK, OscuridadMod.id("mineral_oscuro"));
    public static final RegistryKey<Item> MINERAL_OSCURO_ITEM_KEY =
            RegistryKey.of(RegistryKeys.ITEM, OscuridadMod.id("mineral_oscuro"));

    public static final Block MINERAL_OSCURO = new Block(AbstractBlock.Settings.create()
            .registryKey(MINERAL_OSCURO_KEY)
            .mapColor(MapColor.PURPLE)
            .requiresTool()
            .strength(4.0F, 6.0F)
            .sounds(BlockSoundGroup.DEEPSLATE)
            .luminance(state -> 4));

    public static void register() {
        Registry.register(Registries.BLOCK, MINERAL_OSCURO_KEY, MINERAL_OSCURO);
        Registry.register(Registries.ITEM, MINERAL_OSCURO_ITEM_KEY,
                new BlockItem(MINERAL_OSCURO, new Item.Settings()
                        .registryKey(MINERAL_OSCURO_ITEM_KEY)
                        .useBlockPrefixedTranslationKey()));
    }
}
