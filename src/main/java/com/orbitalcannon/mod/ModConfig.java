package com.orbitalcannon.mod;

import net.minecraftforge.common.config.Config;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

@Config(modid = OrbitalCannonMod.MODID, name = "orbitalcannon")
@Mod.EventBusSubscriber(modid = OrbitalCannonMod.MODID)
public class ModConfig {
    @Config.Comment("Max satellite energy buffer in FE/RF.")
    public static int maxSatelliteEnergyFE = 10000000;

    @Config.Comment("Energy cost for a kinetic orbital strike.")
    public static int kineticStrikeCostFE = 2500000;

    @Config.Comment("Beam visual duration in ticks (20 ticks = 1 sec).")
    public static int beamStrikeDurationTicks = 60;

    @Config.Comment("Cooldown between strikes in ticks.")
    public static int cooldownTicks = 120;

    @Config.Comment("Explosion power of the kinetic rod.")
    public static float kineticExplosionPower = 7.5F;

    @Config.Comment("Max targeting distance for the handheld remote.")
    public static int remoteMaxRange = 192;

    @SubscribeEvent
    public static void onConfigChanged(ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals(OrbitalCannonMod.MODID)) {
            ConfigManager.sync(OrbitalCannonMod.MODID, Config.Type.INSTANCE);
        }
    }
}
