package com.oscuridad;
import net.minecraft.item.Item;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Rarity;

public class ModItems {
    public static final RegistryKey<Item> FRAGMENTO_OSCURO_KEY =
            RegistryKey.of(RegistryKeys.ITEM, OscuridadMod.id("fragmento_oscuro"));
    public static final RegistryKey<Item> ESPADA_OSCURA_KEY =
            RegistryKey.of(RegistryKeys.ITEM, OscuridadMod.id("espada_oscura"));

    public static final Item FRAGMENTO_OSCURO = new Item(new Item.Settings()
            .registryKey(FRAGMENTO_OSCURO_KEY));

    public static final Item ESPADA_OSCURA = new SwordItem(ToolMaterial.NETHERITE, 4.0F, -2.4F, new Item.Settings()
            .registryKey(ESPADA_OSCURA_KEY)
            .rarity(Rarity.EPIC));

    public static void register() {
        Registry.register(Registries.ITEM, FRAGMENTO_OSCURO_KEY, FRAGMENTO_OSCURO);
        Registry.register(Registries.ITEM, ESPADA_OSCURA_KEY, ESPADA_OSCURA);
    }
}
