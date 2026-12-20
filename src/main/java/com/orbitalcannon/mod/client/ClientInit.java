package com.orbitalcannon.mod.client;

import com.orbitalcannon.mod.entity.EntityOrbitalRod;
import net.minecraftforge.fml.client.registry.RenderingRegistry;

public class ClientInit {
    public static void registerEntityRenderers() {
        RenderingRegistry.registerEntityRenderingHandler(
            EntityOrbitalRod.class,
            RenderOrbitalRod::new
        );
    }
}
