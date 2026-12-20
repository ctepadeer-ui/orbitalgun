package com.orbitalcannon.mod;

import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class ModCreativeTab extends CreativeTabs {
    public static final ModCreativeTab INSTANCE = new ModCreativeTab();

    public ModCreativeTab() {
        super(OrbitalCannonMod.MODID);
    }

    @Override
    @SideOnly(Side.CLIENT)
    public ItemStack getTabIconItem() {
        return new ItemStack(ModRegistry.TARGET_REMOTE);
    }
}
