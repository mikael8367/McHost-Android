package com.mchost.compat.dh121;

import com.electronwill.nightconfig.core.file.FileWatcher;
import com.seibel.distanthorizons.api.DhApi;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiAfterDhInitEvent;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiBeforeDhInitEvent;
import com.seibel.distanthorizons.api.methods.events.abstractEvents.DhApiLevelLoadEvent;
import com.seibel.distanthorizons.api.methods.events.sharedParameterObjects.DhApiEventParam;
import com.seibel.distanthorizons.core.dependencyInjection.SingletonInjector;
import com.seibel.distanthorizons.core.util.math.Vec3d;
import com.seibel.distanthorizons.core.util.math.Vec3f;
import com.seibel.distanthorizons.core.wrapperInterfaces.config.IConfigGui;
import com.seibel.distanthorizons.core.wrapperInterfaces.minecraft.IMinecraftRenderWrapper;
import com.seibel.distanthorizons.core.wrapperInterfaces.misc.ILightMapWrapper;
import com.seibel.distanthorizons.core.wrapperInterfaces.world.ILevelWrapper;
import com.seibel.distanthorizons.coreapi.DependencyInjection.ApiEventInjector;
import com.unity3d.ads.core.domain.AndroidGetIsModulesInitEnabled;
import java.awt.Color;
import java.awt.GraphicsEnvironment;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.ModContainer;

/* JADX INFO: loaded from: base.apk:mchost-compat/dh-headless-121.jar:com/mchost/compat/dh121/HeadlessConfigBinding.class */
public final class HeadlessConfigBinding implements ModInitializer {
    public void onInitialize() {
        FabricLoader fabricLoader = FabricLoader.getInstance();
        if (fabricLoader.getEnvironmentType() != EnvType.SERVER) {
            return;
        }
        if (!"2.2.1-a-dev".equals(((ModContainer) fabricLoader.getModContainer("distanthorizons").orElseThrow()).getMetadata().getVersion().getFriendlyString())) {
            throw new IllegalStateException("Unreviewed Distant Horizons config interface");
        }
        System.setProperty("java.awt.headless", AndroidGetIsModulesInitEnabled.ENABLE_MODULES_INIT_VALUE);
        if (!GraphicsEnvironment.isHeadless()) {
            throw new IllegalStateException("Desktop graphics was initialized before McHost dedicated-server binding");
        }
        System.out.println("[McHost] HEADLESS_EARLY_CACHE=true before DH initialization.");
        if (SingletonInjector.INSTANCE.get(IMinecraftRenderWrapper.class, true) == null) {
            SingletonInjector.INSTANCE.bind(IMinecraftRenderWrapper.class, new ServerRenderAbsent());
            System.out.println("[McHost] DH_SERVER_RENDER_ADAPTER bound before SharedApi initialization.");
        }
        registerConfigWatcherShutdown();
        ApiEventInjector.INSTANCE.bind(DhApiBeforeDhInitEvent.class, new DhApiBeforeDhInitEvent() { // from class: com.mchost.compat.dh121.HeadlessConfigBinding.1
            public void beforeDistantHorizonsInit(DhApiEventParam<Void> dhApiEventParam) {
                if (SingletonInjector.INSTANCE.get(IConfigGui.class, true) == null) {
                    SingletonInjector.INSTANCE.bind(IConfigGui.class, new ServerScreenListeners());
                    System.out.println("[McHost] Dedicated-server config listener binding supplied; original DH unchanged.");
                }
            }
        });
        ApiEventInjector.INSTANCE.bind(DhApiAfterDhInitEvent.class, new DhApiAfterDhInitEvent() { // from class: com.mchost.compat.dh121.HeadlessConfigBinding.2
            public void afterDistantHorizonsInit(DhApiEventParam<Void> dhApiEventParam) {
                System.out.println("[McHost] DH_AFTER_INIT original server entrypoint completed.");
            }
        });
        ApiEventInjector.INSTANCE.bind(DhApiLevelLoadEvent.class, new DhApiLevelLoadEvent() { // from class: com.mchost.compat.dh121.HeadlessConfigBinding.3
            public void onLevelLoad(DhApiEventParam<DhApiLevelLoadEvent.EventParam> dhApiEventParam) {
                System.out.println("[McHost] DH_LEVEL_LOADED level=" + ((dhApiEventParam == null || dhApiEventParam.value == null || ((DhApiLevelLoadEvent.EventParam) dhApiEventParam.value).levelWrapper == null) ? false : true) + " world=" + (DhApi.Delayed.worldProxy != null && DhApi.Delayed.worldProxy.worldLoaded()));
            }
        });
    }

    private static void registerConfigWatcherShutdown() {
        try {
            InputStream resourceAsStream = HeadlessConfigBinding.class.getClassLoader().getResourceAsStream("com/electronwill/nightconfig/core/file/FileWatcher.class");
            try {
                if (resourceAsStream == null) {
                    throw new IllegalStateException("Missing reviewed NightConfig class");
                }
                byte[] nBytes = resourceAsStream.readNBytes(65537);
                if (nBytes.length > 65536) {
                    throw new IllegalStateException("NightConfig class budget exceeded");
                }
                if (!"f1db94cc6167ef091ace2b46a56d2b06083d1c5cf53388f5739a42e9b05fe598".equals(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(nBytes)))) {
                    throw new IllegalStateException("Unreviewed NightConfig shutdown API");
                }
                if (resourceAsStream != null) {
                    resourceAsStream.close();
                }
                FileWatcher fileWatcherDefaultInstance = FileWatcher.defaultInstance();
                ServerLifecycleEvents.SERVER_STOPPED.register(minecraftServer -> {
                    try {
                        fileWatcherDefaultInstance.stopFuture().get(5L, TimeUnit.SECONDS);
                        System.out.println("[McHost] NIGHTCONFIG_WATCHER_STOPPED public API completed after Minecraft shutdown.");
                    } catch (InterruptedException e10) {
                        Thread.currentThread().interrupt();
                        throw new IllegalStateException("Interrupted NightConfig shutdown", e10);
                    } catch (ExecutionException | TimeoutException e11) {
                        throw new IllegalStateException("NightConfig shutdown not completed", e11);
                    }
                });
            } catch (Throwable th2) {
                if (resourceAsStream != null) {
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (IOException | NoSuchAlgorithmException e10) {
            throw new IllegalStateException(e10);
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/dh-headless-121.jar:com/mchost/compat/dh121/HeadlessConfigBinding$ServerRenderAbsent.class */
    private static final class ServerRenderAbsent implements IMinecraftRenderWrapper {
        private ServerRenderAbsent() {
        }

        private UnsupportedOperationException unavailable() {
            return new UnsupportedOperationException("Rendering is unavailable on a dedicated server");
        }

        public Vec3f getLookAtVector() {
            throw unavailable();
        }

        public boolean playerHasBlindingEffect() {
            throw unavailable();
        }

        public Vec3d getCameraExactPosition() {
            throw unavailable();
        }

        public Color getFogColor(float f10) {
            throw unavailable();
        }

        public boolean isFogStateSpecial() {
            throw unavailable();
        }

        public Color getSkyColor() {
            throw unavailable();
        }

        public double getFov(float f10) {
            throw unavailable();
        }

        public int getRenderDistance() {
            throw unavailable();
        }

        public int getScreenWidth() {
            throw unavailable();
        }

        public int getScreenHeight() {
            throw unavailable();
        }

        public int getTargetFrameBuffer() {
            throw unavailable();
        }

        public int getDepthTextureId() {
            throw unavailable();
        }

        public int getTargetFrameBufferViewportWidth() {
            throw unavailable();
        }

        public int getTargetFrameBufferViewportHeight() {
            throw unavailable();
        }

        public ILightMapWrapper getLightmapWrapper(ILevelWrapper iLevelWrapper) {
            throw unavailable();
        }

        public void clearTargetFrameBuffer() {
            System.out.println("[McHost] DH_SERVER_FRAMEBUFFER_ABSENT nothing to release.");
        }
    }

    /* JADX INFO: loaded from: base.apk:mchost-compat/dh-headless-121.jar:com/mchost/compat/dh121/HeadlessConfigBinding$ServerScreenListeners.class */
    private static final class ServerScreenListeners implements IConfigGui {
        private final Set<Runnable> listeners = new LinkedHashSet();

        private ServerScreenListeners() {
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
