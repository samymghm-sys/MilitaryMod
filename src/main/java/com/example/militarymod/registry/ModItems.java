package com.example.militarymod.registry;

import com.example.militarymod.MilitaryMod;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

public final class ModItems {
    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MilitaryMod.MOD_ID);

    public static final RegistryObject<Item> FIELD_RADIO = ITEMS.register(
            "field_radio",
            () -> new Item(new Item.Properties().tab(ModCreativeTabs.MILITARYMOD_TAB).stacksTo(1))
    );

    public static final RegistryObject<Item> REPAIR_TOOLKIT = ITEMS.register(
            "repair_toolkit",
            () -> new Item(new Item.Properties().tab(ModCreativeTabs.MILITARYMOD_TAB).stacksTo(1))
    );

    public static final RegistryObject<Item> SUPPLY_CRATE = ITEMS.register(
            "supply_crate",
            () -> new Item(new Item.Properties().tab(ModCreativeTabs.MILITARYMOD_TAB).stacksTo(16))
    );

    public static final RegistryObject<Item> CAPTURE_TOKEN = ITEMS.register(
            "capture_token",
            () -> new Item(new Item.Properties().tab(ModCreativeTabs.MILITARYMOD_TAB).stacksTo(16))
    );

    public static final RegistryObject<Item> VEHICLE_KEY = ITEMS.register(
            "vehicle_key",
            () -> new Item(new Item.Properties().tab(ModCreativeTabs.MILITARYMOD_TAB).stacksTo(1))
    );

    private ModItems() {}

    public static void register() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ITEMS.register(modEventBus);
    }
}
