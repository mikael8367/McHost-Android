package io.gitlab.jfronny.libjf.mainhttp.impl;

import io.gitlab.jfronny.libjf.mainhttp.api.v0.MainHttpHandler;
import io.gitlab.jfronny.libjf.mainhttp.impl.util.ClaimPool;
import java.util.List;
import mchost.compat.DeferredMainHttpActivation;
import mchost.compat.ReviewedMainHttpHandlers;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.event.EventFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-mainhttp-317.jar:io/gitlab/jfronny/libjf/mainhttp/impl/MainHttp.class */
public class MainHttp {
    public static final Event<Runnable> ON_ACTIVATE = EventFactory.createArrayBacked(Runnable.class, listeners -> {
        return () -> {
            for (Runnable listener : listeners) {
                listener.run();
            }
        };
    });
    public static final ClaimPool<Integer> GAME_PORT;
    public static final String MOD_ID = "libjf-mainhttp";
    public static final Logger LOGGER;
    private static final List<MainHttpHandler> activeHandlers;
    private static final byte[] NOT_FOUND;

    static {
        Event<Runnable> event = ON_ACTIVATE;
        DeferredMainHttpActivation.connect((v1) -> {
            r0.register(v1);
        });
        GAME_PORT = new ClaimPool<>();
        LOGGER = LoggerFactory.getLogger(MOD_ID);
        activeHandlers = ReviewedMainHttpHandlers.getActiveHandlers();
        NOT_FOUND = "HTTP/1.1 404 Not Found\nConnection: keep-alive\nContent-Length: 0\n".getBytes();
    }

    public static boolean isEnabled() {
        return !activeHandlers.isEmpty();
    }

    public static byte[] handle(byte[] request) {
        for (MainHttpHandler handler : activeHandlers) {
            byte[] option = handler.handle(request);
            if (option != null) {
                return option;
            }
        }
        return NOT_FOUND;
    }
}
