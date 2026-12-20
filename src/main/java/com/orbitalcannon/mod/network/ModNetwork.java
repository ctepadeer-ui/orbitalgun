package com.orbitalcannon.mod.network;

import com.orbitalcannon.mod.OrbitalCannonMod;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.relauncher.Side;

public class ModNetwork {
    public static final SimpleNetworkWrapper CHANNEL =
        NetworkRegistry.INSTANCE.newSimpleChannel(OrbitalCannonMod.MODID);

    public static void register() {
        CHANNEL.registerMessage(
            PacketOrbitalStrike.Handler.class,
            PacketOrbitalStrike.class,
            0,
            Side.SERVER
        );
    }
}
