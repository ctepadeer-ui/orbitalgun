package com.orbitalcannon.mod.strike;

import com.orbitalcannon.mod.ModConfig;
import com.orbitalcannon.mod.entity.EntityOrbitalRod;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.world.WorldServer;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class StrikeManager {
    private static final Map<UUID, Long> LAST_STRIKE_TICK = new HashMap<>();

    public static boolean triggerStrike(
        WorldServer world,
        BlockPos pos,
        StrikeType type,
        EntityPlayerMP sender
    ) {
        if (sender != null && isOnCooldown(world, sender.getUniqueID())) {
            sender.sendStatusMessage(new TextComponentString("Орбітальна пушка перезаряджається"), true);
            return false;
        }
        if (sender != null) {
            LAST_STRIKE_TICK.put(sender.getUniqueID(), world.getTotalWorldTime());
        }

        StrikeEffects.spawnTargetingColumn(world, pos);
        if (type == StrikeType.KINETIC) {
            EntityOrbitalRod rod = new EntityOrbitalRod(world, pos.getX() + 0.5, pos.getZ() + 0.5);
            world.spawnEntity(rod);
        } else if (type == StrikeType.ION) {
            StrikeEffects.spawnIonBeam(world, pos);
        } else {
            StrikeEffects.spawnEmpPulse(world, pos);
        }
        return true;
    }

    private static boolean isOnCooldown(WorldServer world, UUID id) {
        Long last = LAST_STRIKE_TICK.get(id);
        if (last == null) return false;
        return world.getTotalWorldTime() - last < ModConfig.cooldownTicks;
    }
}
