package com.orbitalcannon.mod.item;

import com.orbitalcannon.mod.ModCreativeTab;
import com.orbitalcannon.mod.OrbitalCannonMod;
import net.minecraft.item.Item;

public class ItemKineticRod extends Item {
    public ItemKineticRod() {
        this.setRegistryName(OrbitalCannonMod.MODID, "kinetic_rod");
        this.setUnlocalizedName("kinetic_rod");
        this.setCreativeTab(ModCreativeTab.INSTANCE);
        this.setMaxStackSize(16);
    }
}
