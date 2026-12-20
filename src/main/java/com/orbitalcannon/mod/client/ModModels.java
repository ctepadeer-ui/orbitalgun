package com.orbitalcannon.mod.client;

import com.orbitalcannon.mod.ModRegistry;
import com.orbitalcannon.mod.OrbitalCannonMod;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;

@Mod.EventBusSubscriber(modid = OrbitalCannonMod.MODID, value = Side.CLIENT)
public class ModModels {
    @SubscribeEvent
    public static void registerModels(ModelRegistryEvent event) {
        register(ModRegistry.TARGET_REMOTE);
        register(ModRegistry.KINETIC_ROD);
        register(ModRegistry.ORBITAL_BEACON_ITEM);
    }

    private static void register(Item item) {
        if (item.getRegistryName() == null) return;
        ModelLoader.setCustomModelResourceLocation(
            item, 0, new ModelResourceLocation(item.getRegistryName(), "inventory")
        );
    }
}
