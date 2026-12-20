package com.orbitalcannon.mod.tile;

import com.orbitalcannon.mod.strike.StrikeManager;
import com.orbitalcannon.mod.strike.StrikeType;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.WorldServer;

public class TileEntityOrbitalBeacon extends TileEntity {
    private boolean wasPowered = false;

    public void onRedstoneSignal(boolean powered) {
        if (powered && !wasPowered && this.world instanceof WorldServer) {
            if (this.world.canSeeSky(this.pos.up())) {
                StrikeManager.triggerStrike(
                    (WorldServer) this.world,
                    this.pos,
                    StrikeType.KINETIC,
                    null
                );
            }
        }
        this.wasPowered = powered;
        this.markDirty();
    }

    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        super.writeToNBT(compound);
        compound.setBoolean("WasPowered", wasPowered);
        return compound;
    }

    @Override
    public void readFromNBT(NBTTagCompound compound) {
        super.readFromNBT(compound);
        this.wasPowered = compound.getBoolean("WasPowered");
    }
}
