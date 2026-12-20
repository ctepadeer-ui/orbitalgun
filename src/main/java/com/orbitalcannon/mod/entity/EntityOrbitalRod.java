package com.orbitalcannon.mod.entity;

import com.orbitalcannon.mod.ModConfig;
import net.minecraft.entity.Entity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.world.World;

public class EntityOrbitalRod extends Entity {
    public EntityOrbitalRod(World worldIn) {
        super(worldIn);
        this.setSize(0.6F, 2.2F);
        this.ignoreFrustumCheck = true;
    }

    public EntityOrbitalRod(World worldIn, double x, double z) {
        this(worldIn);
        this.setPosition(x, 220.0, z);
        this.motionY = -3.8;
    }

    @Override
    protected void entityInit() {}

    @Override
    public void onUpdate() {
        super.onUpdate();
        this.prevPosY = this.posY;
        this.motionY = Math.max(-5.5, this.motionY - 0.12);
        this.move(net.minecraft.entity.MoverType.SELF, 0, this.motionY, 0);

        if (this.world.isRemote) {
            this.world.spawnParticle(
                EnumParticleTypes.FLAME, posX, posY + 1.4, posZ, 0, 0.25, 0
            );
            this.world.spawnParticle(
                EnumParticleTypes.SMOKE_LARGE, posX, posY + 2.0, posZ, 0, 0.35, 0
            );
        } else if (this.onGround || this.collidedVertically || this.posY < 1) {
            this.world.createExplosion(
                this, this.posX, this.posY, this.posZ,
                ModConfig.kineticExplosionPower, true
            );
            this.setDead();
        }
    }

    @Override
    protected void readEntityFromNBT(NBTTagCompound compound) {}

    @Override
    protected void writeEntityToNBT(NBTTagCompound compound) {}
}
