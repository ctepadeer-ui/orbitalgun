package com.orbitalcannon.mod;

import com.orbitalcannon.mod.network.ModNetwork;
import com.orbitalcannon.mod.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;

@Mod(
    modid = OrbitalCannonMod.MODID,
    name = OrbitalCannonMod.NAME,
    version = OrbitalCannonMod.VERSION,
    acceptedMinecraftVersions = "[1.12.2]"
)
public class OrbitalCannonMod {
    public static final String MODID = "orbitalcannon";
    public static final String NAME = "Orbital Cannon";
    public static final String VERSION = "1.0.0";

    @Mod.Instance(MODID)
    public static OrbitalCannonMod instance;

    @SidedProxy(
        clientSide = "com.orbitalcannon.mod.proxy.ClientProxy",
        serverSide = "com.orbitalcannon.mod.proxy.CommonProxy"
    )
    public static CommonProxy proxy;

    public static Logger logger;

    @Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        logger = event.getModLog();
        ModNetwork.register();
        proxy.preInit();
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        proxy.init();
        logger.info("Orbital Cannon 1.12.2 loaded successfully.");
    }
}
