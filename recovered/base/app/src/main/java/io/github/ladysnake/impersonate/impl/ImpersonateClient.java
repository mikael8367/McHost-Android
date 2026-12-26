package io.github.ladysnake.impersonate.impl;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;

/* JADX INFO: loaded from: base.apk:mchost-compat/besmirchment-1201-2-author-annotations.jar:META-INF/jars/impersonate-2.10.0.jar:io/github/ladysnake/impersonate/impl/ImpersonateClient.class */
public final class ImpersonateClient implements ClientModInitializer {
    static final /* synthetic */ boolean $assertionsDisabled;

    static {
        $assertionsDisabled = !ImpersonateClient.class.desiredAssertionStatus();
    }

    public void onInitializeClient() {
        ClientPlayNetworking.registerGlobalReceiver(ServerPlayerSkins.RELOAD_SKIN_PACKET, (client, handler, buf, responseSender) -> {
            client.execute(() -> {
                if (!$assertionsDisabled && client.field_1724 == null) {
                    throw new AssertionError();
                }
                client.field_1724.setPlayerListEntry(null);
            });
        });
    }
}
