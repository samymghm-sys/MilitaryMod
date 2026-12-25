package com.example.militarymod.registry;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public final class ModCreativeTabs {
    public static final CreativeModeTab MILITARYMOD_TAB = new CreativeModeTab("militarymod") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(Items.COMPASS);
        }
    };

    private ModCreativeTabs() {}
}
