package com.orbitalcannon.mod.proxy;

import com.orbitalcannon.mod.client.ClientInit;

public class ClientProxy extends CommonProxy {
    @Override
    public void preInit() {
        ClientInit.registerEntityRenderers();
    }
}
