package com.orbitalcannon.mod;

import com.orbitalcannon.mod.block.BlockOrbitalBeacon;
import com.orbitalcannon.mod.entity.EntityOrbitalRod;
import com.orbitalcannon.mod.item.ItemKineticRod;
import com.orbitalcannon.mod.item.ItemTargetRemote;
import com.orbitalcannon.mod.tile.TileEntityOrbitalBeacon;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.GameRegistry;

@Mod.EventBusSubscriber(modid = OrbitalCannonMod.MODID)
public class ModRegistry {
    public static final Block ORBITAL_BEACON = new BlockOrbitalBeacon();
    public static final Item TARGET_REMOTE = new ItemTargetRemote();
    public static final Item KINETIC_ROD = new ItemKineticRod();
    public static final Item ORBITAL_BEACON_ITEM = createItemBlock(ORBITAL_BEACON);

    private static Item createItemBlock(Block block) {
        return new ItemBlock(block).setRegistryName(block.getRegistryName());
    }

    @SubscribeEvent
    public static void registerBlocks(RegistryEvent.Register<Block> event) {
        event.getRegistry().register(ORBITAL_BEACON);
        GameRegistry.registerTileEntity(
            TileEntityOrbitalBeacon.class,
            new ResourceLocation(OrbitalCannonMod.MODID, "orbital_beacon")
        );
    }

    @SubscribeEvent
    public static void registerItems(RegistryEvent.Register<Item> event) {
        event.getRegistry().registerAll(
            ORBITAL_BEACON_ITEM,
            TARGET_REMOTE,
            KINETIC_ROD
        );
    }

    @SubscribeEvent
    public static void registerEntities(RegistryEvent.Register<EntityEntry> event) {
        EntityEntry rodEntry = EntityEntryBuilder.create()
            .entity(EntityOrbitalRod.class)
            .id(new ResourceLocation(OrbitalCannonMod.MODID, "orbital_rod"), 1)
            .name("orbital_rod")
            .tracker(128, 1, true)
            .build();
        event.getRegistry().register(rodEntry);
    }
}
