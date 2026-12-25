package com.example.militarymod;

import com.example.militarymod.registry.ModItems;
import net.minecraftforge.fml.common.Mod;

@Mod(MilitaryMod.MOD_ID)
public class MilitaryMod {
    public static final String MOD_ID = "militarymod";

    public MilitaryMod() {
        ModItems.register();
    }
}
