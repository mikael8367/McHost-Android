package com.mchost.compat.dhforge;

import com.seibel.distanthorizons.api.DhApi;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiAfterDhInitEvent;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiBeforeDhInitEvent;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiLevelLoadEvent;
import com.seibel.distanthorizons.api.methods.events.sharedParameterObjects.DhApiEventParam;
import com.seibel.distanthorizons.core.dependencyInjection.SingletonInjector;
import com.seibel.distanthorizons.core.wrapperInterfaces.config.IConfigGui;
import com.seibel.distanthorizons.coreapi.DependencyInjection.ApiEventInjector;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.awt.GraphicsEnvironment;
import java.util.LinkedHashSet;
import java.util.Set;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLLoader;

/* JADX INFO: loaded from: base.apk:mchost-compat/dh-forge-headless-221.jar:com/mchost/compat/dhforge/HeadlessConfigBinding.class */
@Mod("mchost_dh_server_221")
public final class HeadlessConfigBinding {
    public HeadlessConfigBinding() {
        if (FMLLoader.getDist().isDedicatedServer()) {
            System.setProperty("java.awt.headless", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
            if (!GraphicsEnvironment.isHeadless()) {
                throw new IllegalStateException("Desktop graphics was initialized before McHost dedicated-server binding");
            }
            System.out.println("[McHost] HEADLESS_EARLY_CACHE=true before DH initialization.");
            ApiEventInjector.INSTANCE.bind(DhApiBeforeDhInitEvent.class, new DhApiBeforeDhInitEvent() { // from class: com.mchost.compat.dhforge.HeadlessConfigBinding.1
                public void beforeDistantHorizonsInit(DhApiEventParam<Void> dhApiEventParam) {
                    if (SingletonInjector.INSTANCE.get(IConfigGui.class, true) == null) {
                        SingletonInjector.INSTANCE.bind(IConfigGui.class, new ServerScreenListeners());
                        System.out.println("[McHost] Dedicated-server config listener binding supplied; original DH unchanged.");
                    }
                }
            });
            ApiEventInjector.INSTANCE.bind(DhApiAfterDhInitEvent.class, new DhApiAfterDhInitEvent() { // from class: com.mchost.compat.dhforge.HeadlessConfigBinding.2
                public void afterDistantHorizonsInit(DhApiEventParam<Void> dhApiEventParam) {
                    System.out.println("[McHost] DH_AFTER_INIT original server entrypoint completed.");
                }
            });
            ApiEventInjector.INSTANCE.bind(DhApiLevelLoadEvent.class, new DhApiLevelLoadEvent() { // from class: com.mchost.compat.dhforge.HeadlessConfigBinding.3
                public void onLevelLoad(DhApiEventParam<DhApiLevelLoadEvent.EventParam> dhApiEventParam) {
                    System.out.println("[McHost] DH_LEVEL_LOADED level=" + ((dhApiEventParam == null || dhApiEventParam.value == null || ((DhApiLevelLoadEvent.EventParam) dhApiEventParam.value).levelWrapper == null) ? false : true) + " world=" + (DhApi.Delayed.worldProxy != null && DhApi.Delayed.worldProxy.worldLoaded()));
                }
            });
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/dh-forge-headless-221.jar:com/mchost/compat/dhforge/HeadlessConfigBinding$ServerScreenListeners.class */
    private static final class ServerScreenListeners implements IConfigGui {
        private final Set<Runnable> listeners;

        private ServerScreenListeners() {
            this.listeners = new LinkedHashSet();
        }

        public synchronized void addOnScreenChangeListener(Runnable runnable) {
            if (runnable == null) {
                throw new IllegalArgumentException("Missing screen listener");
            }
            if (this.listeners.size() >= 64 && !this.listeners.contains(runnable)) {
                throw new IllegalStateException("Config listener budget exceeded");
            }
            this.listeners.add(runnable);
        }

        public synchronized void removeOnScreenChangeListener(Runnable runnable) {
            this.listeners.remove(runnable);
        }
    }
}
