package com.orbitalcannon.mod.strike;

import net.minecraft.entity.effect.EntityLightningBolt;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.WorldServer;

public class StrikeEffects {
    public static void spawnTargetingColumn(WorldServer world, BlockPos pos) {
        for (int y = pos.getY(); y <= Math.min(255, pos.getY() + 64); y += 2) {
            world.spawnParticle(
                EnumParticleTypes.REDSTONE,
                pos.getX() + 0.5, y, pos.getZ() + 0.5,
                2, 0.1, 0.2, 0.1, 0.0
            );
        }
        world.playSound(
            null, pos, SoundEvents.BLOCK_NOTE_PLING,
            SoundCategory.PLAYERS, 1.5F, 0.65F
        );
    }

    public static void spawnIonBeam(WorldServer world, BlockPos pos) {
        world.addWeatherEffect(
            new EntityLightningBolt(world, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, true)
        );
        for (int y = pos.getY(); y <= Math.min(255, pos.getY() + 80); y++) {
            world.spawnParticle(
                EnumParticleTypes.END_ROD,
                pos.getX() + 0.5, y, pos.getZ() + 0.5,
                4, 0.4, 0.15, 0.4, 0.04
            );
        }
        world.createExplosion(null, pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, 6.0F, true);
    }

    public static void spawnEmpPulse(WorldServer world, BlockPos pos) {
        world.playSound(
            null, pos, SoundEvents.ENTITY_LIGHTNING_THUNDER,
            SoundCategory.WEATHER, 2.0F, 1.4F
        );
        for (int i = 0; i < 48; i++) {
            double angle = (Math.PI * 2.0 * i) / 48.0;
            world.spawnParticle(
                EnumParticleTypes.PORTAL,
                pos.getX() + 0.5 + Math.cos(angle) * 6.0,
                pos.getY() + 1.0,
                pos.getZ() + 0.5 + Math.sin(angle) * 6.0,
                3, 0.2, 0.6, 0.2, 0.1
            );
        }
    }
}
