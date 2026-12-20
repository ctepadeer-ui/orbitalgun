package com.orbitalcannon.mod.block;

import com.orbitalcannon.mod.ModCreativeTab;
import com.orbitalcannon.mod.OrbitalCannonMod;
import com.orbitalcannon.mod.tile.TileEntityOrbitalBeacon;
import net.minecraft.block.Block;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class BlockOrbitalBeacon extends Block {
    public BlockOrbitalBeacon() {
        super(Material.IRON);
        this.setRegistryName(OrbitalCannonMod.MODID, "orbital_beacon");
        this.setUnlocalizedName("orbital_beacon");
        this.setHardness(12.0F);
        this.setResistance(600.0F);
        this.setCreativeTab(ModCreativeTab.INSTANCE);
    }

    @Override
    public boolean hasTileEntity(IBlockState state) {
        return true;
    }

    @Override
    public TileEntity createTileEntity(World world, IBlockState state) {
        return new TileEntityOrbitalBeacon();
    }

    @Override
    public void neighborChanged(IBlockState state, World world, BlockPos pos, Block block, BlockPos fromPos) {
        if (world.isRemote) return;
        TileEntity te = world.getTileEntity(pos);
        if (te instanceof TileEntityOrbitalBeacon) {
            boolean powered = world.isBlockPowered(pos);
            ((TileEntityOrbitalBeacon) te).onRedstoneSignal(powered);
        }
    }
}
